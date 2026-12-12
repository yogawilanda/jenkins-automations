def call(Map cfg = [:]) {
    pipeline {
        agent any

        options {
            timestamps()
            disableConcurrentBuilds()
            buildDiscarder(logRotator(numToKeepStr: '15'))
        }

        stages {
            stage('Host Pre-Flight Audit') {
                steps {
                    serverHealthCheck()
                }
            }

            stage('Build & Package') {
                steps {
                    buildStack(
                        stack: cfg.stack,
                        appName: cfg.appName,
                        simulateBuild: cfg.get('simulateBuild', true)
                    )
                }
            }

            stage('Quality & Security Gates') {
                steps {
                    runQualityGates(stack: cfg.stack)
                }
            }

            stage('Deploy Staging') {
                steps {
                    simDeploy(
                        appName: cfg.appName,
                        env: 'staging',
                        simulateFail: false
                    )
                }
            }

            stage('Production Approval') {
                when { expression { cfg.get('requireApproval', true) } }
                steps {
                    timeout(time: 15, unit: 'MINUTES') {
                        input message: "Promote ${cfg.appName} (${cfg.stack}) to Production?", ok: 'Approve Release'
                    }
                }
            }

            stage('Deploy Production') {
                steps {
                    simDeploy(
                        appName: cfg.appName,
                        env: 'production',
                        simulateFail: cfg.get('simulateFail', false)
                    )
                }
                post {
                    failure {
                        simRollback(appName: cfg.appName, env: 'production')
                    }
                }
            }
        }

        post {
            always {
                cleanWs()
            }
        }
    }
}
