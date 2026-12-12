package com.enterprise.cicd.config

class StackConfig implements Serializable {
    String name
    String buildCmd
    String testCmd
    int timeoutMinutes

    StackConfig(Map data = [:]) {
        this.name = data.name ?: 'shell'
        this.buildCmd = data.buildCmd ?: 'echo "No build command defined"'
        this.testCmd = data.testCmd ?: 'echo "No test command defined"'
        this.timeoutMinutes = (data.timeoutMinutes ?: 10) as int
    }
}
