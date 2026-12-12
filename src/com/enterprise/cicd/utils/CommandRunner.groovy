package com.enterprise.cicd.utils

class CommandRunner implements Serializable {
    def steps
    boolean dryRun

    CommandRunner(steps, boolean dryRun = false) {
        this.steps = steps
        this.dryRun = dryRun
    }

    void exec(String cmd, String label = '') {
        if (label) {
            steps.echo ">>> [${label}]"
        }
        if (dryRun) {
            steps.echo "[DRY-RUN] ${cmd}"
        } else {
            steps.sh cmd
        }
    }
}
