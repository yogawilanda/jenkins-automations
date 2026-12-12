package com.enterprise.cicd.core

class ReleaseEngine implements Serializable {
    def steps

    ReleaseEngine(steps) {
        this.steps = steps
    }

    String prepareReleaseDir(String env, String appName, String buildNumber) {
        String baseDir = "/opt/sim-deploy/${env}/${appName}"
        String releasePath = "${baseDir}/releases/rel-${buildNumber}"
        steps.sh "mkdir -p '${releasePath}'"
        return releasePath
    }

    void atomicSwitch(String env, String appName, String releasePath) {
        String baseDir = "/opt/sim-deploy/${env}/${appName}"
        steps.sh """
            if [ -L "${baseDir}/current" ]; then
                readlink -f "${baseDir}/current" > "${baseDir}/.previous_release"
            fi
            ln -sfn "${releasePath}" "${baseDir}/current"
        """
    }

    void rollback(String env, String appName) {
        String baseDir = "/opt/sim-deploy/${env}/${appName}"
        steps.sh """
            if [ -f "${baseDir}/.previous_release" ]; then
                PREV_TARGET=\$(cat "${baseDir}/.previous_release")
                if [ -d "\$PREV_TARGET" ]; then
                    ln -sfn "\$PREV_TARGET" "${baseDir}/current"
                    echo "[ROLLBACK] Reverted ${env}/${appName}/current -> \$PREV_TARGET"
                else
                    echo "[ROLLBACK] Previous release directory missing: \$PREV_TARGET"
                    exit 1
                fi
            else
                echo "[ROLLBACK] No .previous_release pointer found for ${env}/${appName}"
            fi
        """
    }
}
