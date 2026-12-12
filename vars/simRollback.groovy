import com.enterprise.cicd.core.ReleaseEngine

def call(Map config = [:]) {
    def appName   = config.appName ?: error("simRollback: 'appName' is required")
    def targetEnv = config.env ?: 'staging'

    def engine = new ReleaseEngine(this)
    engine.rollback(targetEnv, appName)
}
