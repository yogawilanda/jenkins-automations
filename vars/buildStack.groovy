import com.enterprise.cicd.core.ArtifactManager

def call(Map config = [:]) {
    def stack         = config.stack ?: error("buildStack: 'stack' is required")
    def appName       = config.appName ?: 'sample-app'
    def simulateBuild = config.containsKey('simulateBuild') ? config.simulateBuild : true

    def stacksYaml = readYaml(text: libraryResource('config/stacks.yaml'))
    def stackSpec  = stacksYaml.stacks[stack] ?: error("Unsupported stack: ${stack}")

    echo "=== [BUILD] App: ${appName} | Stack: ${stack} | Simulate: ${simulateBuild} ==="
    sh 'rm -rf build-out && mkdir -p build-out'

    if (simulateBuild) {
        sh """
            echo "Simulated binary/bundle for ${appName} (${stack}) build #${BUILD_NUMBER}" > build-out/${appName}-${stack}.artifact
        """
    } else {
        sh stackSpec.buildCmd
    }

    def artifacts = new ArtifactManager(this)
    artifacts.writeManifest('build-out', [
        appName    : appName,
        stack      : stack,
        buildNumber: env.BUILD_NUMBER,
        gitCommit  : env.GIT_COMMIT ?: 'local-sim'
    ])
}
