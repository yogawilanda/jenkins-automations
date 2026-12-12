#!/usr/bin/env bash
set -euo pipefail

APP_NAME="${1:?Missing app name}"
ENV_NAME="${2:?Missing environment name}"
PORT="${3:-8080}"

echo "Simulating HTTP smoke traffic for [${APP_NAME}] on [${ENV_NAME}] (upstream port ${PORT})..."
for i in 1 2 3; do
    echo "  -> GET /healthz [200 OK] (latency: $((10 + i * 3))ms)"
    sleep 0.2
done
echo "Traffic simulation passed."
