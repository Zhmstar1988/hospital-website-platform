# 混沌工程 (Chaos Mesh)

## 场景 1: Seata 网络分区
`yaml
apiVersion: chaos-mesh.org/v1alpha1
kind: NetworkChaos
metadata: { name: seata-partition }
spec:
  action: partition
  mode: all
  selector: { namespaces: [hospital], pods: { name: seata-server } }
  direction: to
  target: { selector: { namespaces: [hospital], pods: { name: prescription } }, mode: all }
`
预期: 分区后 prescribePatient 超时回滚, undo_log 被清理。

## 场景 2: Pharmacy 宕机
预期: 库存回滚, 处方不写入, 不产生孤儿数据。
