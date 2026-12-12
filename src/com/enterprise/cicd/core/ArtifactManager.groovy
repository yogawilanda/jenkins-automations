package com.enterprise.cicd.core

class ArtifactManager implements Serializable {
    def steps

    ArtifactManager(steps) {
        this.steps = steps
    }

    void writeManifest(String outputDir, Map meta) {
        String timestamp = new Date().format("yyyy-MM-dd'T'HH:mm:ss'Z'", TimeZone.getTimeZone('UTC'))
        String json = """{
  "appName": "${meta.appName}",
  "stack": "${meta.stack}",
  "buildNumber": "${meta.buildNumber}",
  "gitCommit": "${meta.gitCommit ?: 'local-sim'}",
  "builtAt": "${timestamp}"
}"""
        steps.writeFile file: "${outputDir}/release-manifest.json", text: json
        steps.sh "cd '${outputDir}' && sha256sum * > SHA256SUMS"
    }
}
