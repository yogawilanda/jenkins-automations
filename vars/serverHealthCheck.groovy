def call() {
    def scriptContent = libraryResource('scripts/server-check.sh')
    writeFile file: '.tmp-server-check.sh', text: scriptContent
    sh 'chmod +x .tmp-server-check.sh && ./.tmp-server-check.sh && rm -f .tmp-server-check.sh'
}
