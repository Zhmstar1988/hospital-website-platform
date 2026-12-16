-- ============================================
-- V1__init.sql — appointment-service
-- 原始表: yuyueguahao
-- ============================================

CREATE TABLE IF NOT EXISTS yuyueguahao (
  id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  keshibianhao varchar(200) DEFAULT NULL COMMENT '科室编号',
  keshileixing varchar(200) DEFAULT NULL COMMENT '科室类型',
  yishixingming varchar(200) DEFAULT NULL COMMENT '医师姓名',
  guahaofei int(11) DEFAULT NULL COMMENT '挂号费',
  guahaoshijian datetime DEFAULT NULL COMMENT '挂号时间',
  eizhu longtext COMMENT '备注',
  shouji varchar(200) DEFAULT NULL COMMENT '手机',
  zhanghao varchar(200) DEFAULT NULL COMMENT '账号',
  sfsh varchar(200) DEFAULT '否' COMMENT '是否审核',
  shhf longtext COMMENT '审核回复',
  ispay varchar(200) DEFAULT '未支付' COMMENT '是否支付',
  PRIMARY KEY (id),
  KEY idx_zhanghao (zhanghao),
  KEY idx_yishixingming (yishixingming)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='预约挂号';
