folder('CI-CD-Simulations') {
    displayName('CI/CD Simulations')
    description('Auto-generated pipelines from jenkins-automations repository')
}

def repoUrl = 'https://github.com/yogawilanda/jenkins-automations.git'

def pipelines = [
    [name: 'test-pipeline',        script: 'pipelines/polyglot-sim.Jenkinsfile',        desc: 'Interactive multi-stack CI/CD simulation'],
    [name: 'ops-server-audit',    script: 'pipelines/ops-server-audit.Jenkinsfile',    desc: 'Periodic AlmaLinux 9 host health check'],
    [name: 'java-spring-service', script: 'pipelines/java-spring-service.Jenkinsfile', desc: 'Java Spring Boot microservice pipeline'],
    [name: 'php-laravel-portal',  script: 'pipelines/php-laravel-portal.Jenkinsfile',  desc: 'PHP Laravel monolith pipeline'],
    [name: 'node-react-frontend', script: 'pipelines/node-react-frontend.Jenkinsfile', desc: 'Node/React SPA pipeline']
]

pipelines.each { p ->
    pipelineJob("CI-CD-Simulations/${p.name}") {
        description(p.desc)
        definition {
            cpsScm {
                scm {
                    git {
                        remote { url(repoUrl) }
                        branch('*/main')
                    }
                }
                scriptPath(p.script)
            }
        }
    }
}
