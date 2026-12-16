-- ============================================
-- V1__init.sql — pharmacy-service
-- 原始表: yaokuxinxi, yaopinleixing
-- 扩展: yaokuxinxi.shuliang 作为库存字段 (Seata AT 原子扣减)
-- ============================================

CREATE TABLE IF NOT EXISTS yaopinleixing (
  id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  leixing varchar(200) DEFAULT NULL COMMENT '类型',
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='药品类型';

CREATE TABLE IF NOT EXISTS yaokuxinxi (
  id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  yaopinmingcheng varchar(200) DEFAULT NULL COMMENT '药品名称',
  yaopinleixing varchar(200) DEFAULT NULL COMMENT '药品类型',
  yaopinjieshao longtext COMMENT '药品介绍',
  zhuzhigongneng longtext COMMENT '主治功能',
  jiage int(11) DEFAULT NULL COMMENT '价格',
  zhuyishixiang longtext COMMENT '注意事项',
  gongyingchangjia varchar(200) DEFAULT NULL COMMENT '供应厂家',
  shengchanriqi date DEFAULT NULL COMMENT '生产日期',
  xiangqing longtext COMMENT '详情',
  	upian varchar(200) DEFAULT NULL COMMENT '图片',
  shuliang int(11) DEFAULT 100 COMMENT '库存数量 (运行时扩展)',
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='药库信息';
