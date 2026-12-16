# 09 项目框架总览

`
hospital-website-platform/
├── platform/              # 公共库
│   ├── common-core/       # Result, ErrorCode, BizException, UserContext
│   └── common-starter/    # HospitalAutoConfiguration + GlobalExceptionHandler
├── apps/                  # 12 微服务
│   ├── gateway/           # 8080 Reactive + JJWT + RateLimit
│   ├── auth/              # 8081 JJWT 签发
│   ├── user/              # 8082 yonghu CRUD
│   ├── department/        # 8083 keshileixing + yishi + menzhenxinxi
│   ├── appointment/       # 8084 yuyueguahao 状态机
│   ├── prescription/      # 8085 @GlobalTransactional("prescribePatient")
│   ├── pharmacy/          # 8086 原子库存扣减
│   ├── payment/           # 8087 Mock 支付 + 对账
│   ├── medical/           # 8088 tijianbaogao + ES
│   ├── community/         # 8089 guanyuwomen + news + config
│   ├── reporting/         # 8090 ClickHouse 宽表聚合
│   └── ops/               # 8091 运维健康检查
├── infra/                 # Docker Compose + Nacos + Prometheus
├── deploy/                # Helm + K8s + Istio + ArgoCD
├── ci/                    # Jenkinsfile + GitHub Actions
├── db/                    # Schema 初始化
├── scripts/               # 一键部署脚本
├── docs/                  # 23 篇架构/测试/部署文档
└── frontends/             # web-c + console 两个 Vue3 SPA
`
"@ },
    @{ Path="docs/architecture/10-security.md"; Title="10 安全设计"; Content=@"
## 网关安全
- JWT HS256 (32+ byte secret)
- 白名单: /api/auth/login, /api/auth/register, /api/community/news/**
- Header 注入: X-User-Id, X-User-Role, X-Trace-Id

## 限流 (Gateway Reactive)
- 普通路径: 60 req/min
- 登录注册: 10 req/min
- Redis DOWN → 放行 (优雅降级)

## RBAC 角色
| 角色 | 权限 |
|------|------|
| admin | 全量 |
| yonghu (用户) | 预约、开方查看 |
| yishi (医师) | 开方、患者管理 |

## Istio AuthorizationPolicy
- 服务间调用强制 mTLS
- prescription-service 仅允许 hospital 命名空间内调用
