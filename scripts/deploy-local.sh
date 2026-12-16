#!/usr/bin/env bash
# deploy-local.sh - 一键本地部署
set -euo pipefail
cd "$(dirname "$0")/.."

echo "[1/4] 初始化数据库..."
docker compose up -d mysql
sleep 15

echo "[2/4] 启动 Nacos + Redis + Seata..."
docker compose up -d nacos redis seata-server
sleep 20

echo "[3/4] 构建所有服务..."
for svc in gateway auth user department appointment prescription pharmacy payment medical community reporting ops; do
    echo "  Building $svc..."
    docker build -f "apps/$svc/Dockerfile" -t "hospital-$svc:latest" .
done

echo "[4/4] 启动所有服务..."
docker compose up -d

echo "OK 本地部署完成"
echo "  Gateway:    http://localhost:8080"
echo "  Nacos:      http://localhost:8848/nacos"
echo "  Seata:      http://localhost:8091"
