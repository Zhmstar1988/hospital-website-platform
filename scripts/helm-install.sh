#!/usr/bin/env bash
# helm-install.sh - Helm Chart 独立安装
set -euo pipefail
cd "$(dirname "$0")/.."

ENV="${1:-dev}"
RELEASE="hospital-$ENV"
CHART="deploy/helm/hospital-website-platform"

helm upgrade --install "$RELEASE" "$CHART" \
    -f "$CHART/values.yaml" \
    -f "$CHART/values/$ENV.yaml" \
    --namespace hospital \
    --create-namespace \
    --wait

echo "OK Helm release $RELEASE ready"
helm status "$RELEASE"
