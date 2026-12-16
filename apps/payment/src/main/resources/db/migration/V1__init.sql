-- ============================================
-- V1__init.sql — payment-service
-- 原始表: jiaofeiqingdan (独立副本)
-- ============================================

CREATE TABLE IF NOT EXISTS jiaofeiqingdan (
  id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  eiyongbianhao varchar(200) DEFAULT NULL COMMENT '费用编号',
  eiyongxiangmu longtext COMMENT '费用项目',
  eiyongjiage int(11) DEFAULT NULL COMMENT '费用价格',
  eiyongxiangqing longtext COMMENT '费用详情',
  jianmianjine int(11) DEFAULT NULL COMMENT '减免金额',
  jianmianyuanyin longtext COMMENT '减免原因',
  shifujine varchar(200) DEFAULT NULL COMMENT '实付金额',
  zhanghao varchar(200) DEFAULT NULL COMMENT '账号',
  xingming varchar(200) DEFAULT NULL COMMENT '姓名',
  sfsh varchar(200) DEFAULT '否' COMMENT '是否审核',
  shhf longtext COMMENT '审核回复',
  ispay varchar(200) DEFAULT '未支付' COMMENT '是否支付',
  PRIMARY KEY (id),
  UNIQUE KEY uk_feiyongbianhao (eiyongbianhao)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='缴费清单';

-- Seata AT 必需 undo_log
CREATE TABLE IF NOT EXISTS undo_log (
    id            bigint(20)       NOT NULL AUTO_INCREMENT COMMENT '主键',
    ranch_id     bigint(20)       NOT NULL,
    xid           varchar(128)     NOT NULL,
    context       varchar(128)     NOT NULL,
    ollback_info longblob         NOT NULL,
    log_status    int(11)          NOT NULL,
    log_created   datetime         NOT NULL,
    log_modified  datetime         NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY ux_branch_id (ranch_id),
    KEY idx_xid (xid)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='AT undo table';
