#!/usr/bin/env bash
set -euo pipefail

CURRENT_PATH="${1:?Missing current release symlink path}"
SIMULATE_FAIL="${2:-false}"

echo "Verifying active release symlink: ${CURRENT_PATH}"

if [ "${SIMULATE_FAIL}" = "true" ]; then
    echo "ERROR: Simulated post-deploy health check failure!" >&2
    exit 1
fi

if [ ! -L "${CURRENT_PATH}" ] || [ ! -d "${CURRENT_PATH}" ]; then
    echo "ERROR: Symlink ${CURRENT_PATH} does not resolve to a valid directory!" >&2
    exit 1
fi

if [ ! -f "${CURRENT_PATH}/release-manifest.json" ]; then
    echo "ERROR: release-manifest.json missing in ${CURRENT_PATH}" >&2
    exit 1
fi

(cd "${CURRENT_PATH}" && sha256sum -c SHA256SUMS)
echo "Release integrity verified successfully."
