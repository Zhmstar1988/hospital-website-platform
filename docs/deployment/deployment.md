# 部署指南

## 方式一: Docker Compose (本地)

`ash
bash scripts/deploy-local.sh
curl http://localhost:8080/api/auth/login?username=admin&password=123456
`

## 方式二: K8s + Helm

`ash
# Dev
bash scripts/helm-install.sh dev

# Staging (Istio PERMISSIVE)
bash scripts/helm-install.sh staging

# Prod (Istio STRICT + HPA 2-20)
bash scripts/helm-install.sh prod
`

## 方式三: ArgoCD GitOps

`yaml
apiVersion: argoproj.io/v1alpha1
kind: Application
metadata:
  name: hospital-prod
  namespace: argocd
spec:
  project: default
  source:
    repoURL: https://github.com/Zhmstar1988/hospital-website-platform.git
    targetRevision: main
    path: deploy/helm/hospital-website-platform
  destination:
    server: https://kubernetes.default.svc
    namespace: hospital-prod
  syncPolicy: { automated: { prune: true, selfHeal: true } }
`

## 故障排查

| 问题 | 排查 |
|------|------|
| 服务启动 Flyway 失败 | docker compose logs <svc> → 看 SQL 语法 |
| Gateway 404 | 检查 Nacos 注册 + routes 配置 |
| Seata rollback | 看 Seata Server 控制台 undo_log |
| Gateway Redis 不可用 | ReactiveStringRedisTemplate → 降级放行 |
