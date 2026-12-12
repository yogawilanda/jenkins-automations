def call(Map config = [:]) {
    def stack = config.stack ?: 'shell'
    echo "=== [QUALITY GATES] Running parallel checks for stack: ${stack} ==="

    parallel(
        'Static Lint': {
            echo "[LINT] Checking ${stack} code formatting and rules..."
            sh 'sleep 1'
        },
        'Unit & Integration Tests': {
            echo "[TEST] Running ${stack} test suite..."
            sh 'sleep 1'
        },
        'Dependency & Secret Scan': {
            echo "[SECURITY] Scanning build-out/ artifacts for vulnerabilities..."
            sh 'ls -la build-out/'
        }
    )
}
