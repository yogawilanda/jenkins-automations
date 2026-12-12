#!/usr/bin/env bash
set -euo pipefail

echo "=== MULAI PENGECEKAN SERVER ==="
whoami
hostname -I || hostname
uptime
echo "--- Penggunaan Memori ---"
free -h
echo "--- Kapasitas Disk ---"
df -h /
echo "=== SELESAI ==="
