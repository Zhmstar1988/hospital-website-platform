#!/usr/bin/env bash
# k8s-apply.sh - 一键部署到 K8s
set -euo pipefail
cd "$(dirname "$0")/.."

ENV="${1:-dev}"
echo "Deploying to K8s [$ENV]..."

kubectl apply -f deploy/k8s/base/namespace.yaml
helm upgrade --install "hospital-$ENV" deploy/helm/hospital-website-platform \
    -f "deploy/helm/hospital-website-platform/values/$ENV.yaml" \
    --namespace hospital \
    --create-namespace

echo "OK Helm deploy done, waiting for pods..."
kubectl rollout status "deployment/hospital-gateway" -n hospital --timeout=120s
echo "OK All pods ready"
