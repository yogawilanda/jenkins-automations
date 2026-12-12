@Library('jenkins-automations@main') _

pipeline {
    agent any

    options {
        timestamps()
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    triggers {
        cron('H */6 * * *')
    }

    stages {
        stage('Server Health Check') {
            steps {
                serverHealthCheck()
            }
        }
    }

    post {
        always {
            cleanWs()
        }
    }
}
