#!/usr/bin/env bash
# smoke.sh - 冒烟测试
set -euo pipefail
GATEWAY="${1:-http://localhost:8080}"

echo "Running smoke tests against $GATEWAY ..."
declare -A SERVICES=(
    [user]="/api/user/yonghu/list"
    [department]="/api/department/yishi/list"
    [appointment]="/api/appointment/yuyueguahao/list"
    [pharmacy]="/api/pharmacy/yaokuxinxi/1"
    [medical]="/api/medical/menzhen/list"
    [community]="/api/community/news/list"
)

PASS=0; FAIL=0
for svc in "${!SERVICES[@]}"; do
    resp=$(curl -s -o /dev/null -w "%{http_code}" "$GATEWAY${SERVICES[$svc]}" || echo "000")
    if [ "$resp" = "200" ] || [ "$resp" = "401" ]; then
        echo "OK $svc ($resp)"; PASS=$((PASS+1))
    else
        echo "X  $svc ($resp)"; FAIL=$((FAIL+1))
    fi
done
echo ""
echo "Pass: $PASS / Fail: $FAIL"
exit $FAIL
