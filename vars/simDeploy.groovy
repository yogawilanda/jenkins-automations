import com.enterprise.cicd.core.ReleaseEngine

def call(Map config = [:]) {
    def appName      = config.appName ?: error("simDeploy: 'appName' is required")
    def targetEnv    = config.env ?: 'staging'
    def simulateFail = config.simulateFail ?: false

    def envYaml = readYaml(text: libraryResource('config/environments.yaml'))
    def envSpec = envYaml.environments[targetEnv] ?: error("Unknown environment: ${targetEnv}")

    def engine = new ReleaseEngine(this)
    String releasePath = engine.prepareReleaseDir(targetEnv, appName, env.BUILD_NUMBER)

    echo "=== [DEPLOY SIM] ${appName} -> ${targetEnv} (${releasePath}) ==="
    sh "cp -r build-out/* '${releasePath}/'"

    def upstreamTpl = libraryResource('templates/nginx-upstream.conf.tpl')
    def renderedConf = upstreamTpl
        .replace('${APP_NAME}', appName)
        .replace('${ENVIRONMENT}', targetEnv)
        .replace('${PORT}', envSpec.port.toString())
    writeFile file: "${releasePath}/nginx-upstream.conf", text: renderedConf

    engine.atomicSwitch(targetEnv, appName, releasePath)

    writeFile file: '.tmp-verify.sh', text: libraryResource('scripts/verify-release.sh')
    writeFile file: '.tmp-traffic.sh', text: libraryResource('scripts/mock-traffic.sh')
    writeFile file: '.tmp-cleanup.sh', text: libraryResource('scripts/cleanup-releases.sh')

    try {
        sh """
            chmod +x .tmp-verify.sh .tmp-traffic.sh .tmp-cleanup.sh
            ./.tmp-verify.sh "/opt/sim-deploy/${targetEnv}/${appName}/current" "${simulateFail}"
            ./.tmp-traffic.sh "${appName}" "${targetEnv}" "${envSpec.port}"
            ./.tmp-cleanup.sh "/opt/sim-deploy/${targetEnv}/${appName}/releases" "${envSpec.keepReleases}"
        """
    } finally {
        sh 'rm -f .tmp-verify.sh .tmp-traffic.sh .tmp-cleanup.sh'
    }
}
