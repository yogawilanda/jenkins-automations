@Library('jenkins-automations@main') _

pipeline {
    agent any

    options {
        timestamps()
        disableConcurrentBuilds()
        buildDiscarder(logRotator(numToKeepStr: '20'))
    }

    parameters {
        choice(
            name: 'STACK', choices: ['java', 'laravel', 'node', 'docker', 'shell'], description: 'Application stack to simulate')
        string(name: 'APP_NAME', defaultValue: 'payment-gateway', description: 'Simulated service name')
        booleanParam(name: 'SIMULATE_BUILD_ONLY', defaultValue: true, description: 'Generate mock artifacts instead of running real compilers')
        booleanParam(name: 'SIMULATE_DEPLOY_FAILURE', defaultValue: false, description: 'Trigger post-deploy failure in Production to test automatic rollback')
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
                    stack: params.STACK,
                    appName: params.APP_NAME,
                    simulateBuild: params.SIMULATE_BUILD_ONLY
                )
            }
        }

        stage('Quality & Security Gates') {
            steps {
                runQualityGates(stack: params.STACK)
            }
        }

        stage('Deploy Staging') {
            steps {
                simDeploy(
                    appName: params.APP_NAME,
                    env: 'staging',
                    simulateFail: false
                )
            }
        }

        stage('Production Approval Gate') {
            steps {
                timeout(time: 15, unit: 'MINUTES') {
                    input message: "Promote ${params.APP_NAME} (${params.STACK}) to Production?", ok: 'Approve Release'
                }
            }
        }

        stage('Deploy Production') {
            steps {
                simDeploy(
                    appName: params.APP_NAME,
                    env: 'production',
                    simulateFail: params.SIMULATE_DEPLOY_FAILURE
                )
            }
            post {
                failure {
                    simRollback(
                        appName: params.APP_NAME,
                        env: 'production'
                    )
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
