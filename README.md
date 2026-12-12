# jenkins-automations

Modular Jenkins Shared Library & CI/CD simulation framework for **WSL2 AlmaLinux 9**.

## Prerequisites
1. **Jenkins Plugins:** Ensure `Pipeline: Declarative`, `Pipeline Utility Steps` (provides `readYaml`), and `Job DSL` are installed.
2. **Sandbox Target Directory:**
   sudo mkdir -p /opt/sim-deploy/{staging,production}
   sudo chown -R jenkins:jenkins /opt/sim-deploy
3. **Global Pipeline Library:** Register this repository under **Manage Jenkins -> System -> Global Pipeline Libraries** with the name `jenkins-automations` and default version `main`.
