-- ============================================
-- V2__seata_undo_log.sql
-- Seata AT 模式必需 undo_log 表！
-- 所有参与分布式事务的服务都需要这张表
-- ============================================

CREATE TABLE IF NOT EXISTS undo_log (
    id            bigint(20)       NOT NULL AUTO_INCREMENT COMMENT '主键',
    ranch_id     bigint(20)       NOT NULL COMMENT 'branch transaction id',
    xid           varchar(128)     NOT NULL COMMENT 'global transaction id',
    context       varchar(128)     NOT NULL COMMENT 'undo_log context, such as serialization',
    ollback_info longblob         NOT NULL COMMENT 'rollback info',
    log_status    int(11)          NOT NULL COMMENT '0: normal, 1: deleted',
    log_created   datetime         NOT NULL COMMENT 'create datetime',
    log_modified  datetime         NOT NULL COMMENT 'modify datetime',
    PRIMARY KEY (id),
    UNIQUE KEY ux_branch_id (ranch_id),
    KEY idx_xid (xid)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='AT transaction mode undo table';
