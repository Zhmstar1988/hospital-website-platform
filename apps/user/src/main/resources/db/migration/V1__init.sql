-- ============================================
-- V1__init.sql — user-service
-- 原始表: yonghu, storeup
-- ============================================

CREATE TABLE IF NOT EXISTS yonghu (
  id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  zhanghao varchar(200) NOT NULL COMMENT '账号',
  mima varchar(200) NOT NULL COMMENT '密码',
  xingming varchar(200) NOT NULL COMMENT '姓名',
  xingbie varchar(200) DEFAULT NULL COMMENT '性别',
  shouji varchar(200) DEFAULT NULL COMMENT '手机',
  youxiang varchar(200) DEFAULT NULL COMMENT '邮箱',
  shenfenzheng varchar(200) DEFAULT NULL COMMENT '身份证',
  PRIMARY KEY (id),
  UNIQUE KEY uk_zhanghao (zhanghao)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户';

CREATE TABLE IF NOT EXISTS storeup (
  id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  userid bigint(20) NOT NULL COMMENT '用户id',
  efid bigint(20) DEFAULT NULL COMMENT '收藏id',
  	ablename varchar(200) DEFAULT NULL COMMENT '表名',
  
ame varchar(200) NOT NULL COMMENT '收藏名称',
  picture varchar(200) NOT NULL COMMENT '收藏图片',
  PRIMARY KEY (id),
  KEY idx_userid (userid)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='收藏表';
