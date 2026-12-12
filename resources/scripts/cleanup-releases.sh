#!/usr/bin/env bash
set -euo pipefail

RELEASES_DIR="${1:?Missing releases directory path}"
KEEP_COUNT="${2:-5}"

if [ ! -d "${RELEASES_DIR}" ]; then
    echo "Releases directory ${RELEASES_DIR} does not exist yet. Skipping cleanup."
    exit 0
fi

echo "Pruning old releases in ${RELEASES_DIR} (keeping latest ${KEEP_COUNT})..."
cd "${RELEASES_DIR}"
ls -1dt rel-* 2>/dev/null | tail -n +$((KEEP_COUNT + 1)) | xargs -r rm -rf
echo "Cleanup complete."
