package com.enterprise.cicd.config

class EnvironmentConfig implements Serializable {
    String name
    String deployRoot
    boolean requireApproval
    int keepReleases

    EnvironmentConfig(Map data = [:]) {
        this.name = data.name ?: 'staging'
        this.deployRoot = data.deployRoot ?: "/opt/sim-deploy/${this.name}"
        this.requireApproval = data.containsKey('requireApproval') ? data.requireApproval : false
        this.keepReleases = (data.keepReleases ?: 5) as int
    }
}
