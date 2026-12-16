-- ============================================
-- V1__init.sql — department-service
-- 原始表: keshileixing, yishi, menzhenxinxi
-- ============================================

CREATE TABLE IF NOT EXISTS keshileixing (
  id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  leixing varchar(200) DEFAULT NULL COMMENT '类型',
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='科室类型';

CREATE TABLE IF NOT EXISTS yishi (
  id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  yishigonghao varchar(200) NOT NULL COMMENT '医师工号',
  mima varchar(200) NOT NULL COMMENT '密码',
  yishixingming varchar(200) NOT NULL COMMENT '医师姓名',
  xingbie varchar(200) DEFAULT NULL COMMENT '性别',
  zhicheng varchar(200) DEFAULT NULL COMMENT '职称',
  shouji varchar(200) DEFAULT NULL COMMENT '手机',
  youxiang varchar(200) DEFAULT NULL COMMENT '邮箱',
  shenfenzheng varchar(200) DEFAULT NULL COMMENT '身份证',
  	upian varchar(200) DEFAULT NULL COMMENT '图片',
  PRIMARY KEY (id),
  UNIQUE KEY uk_yishigonghao (yishigonghao)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='医师';

CREATE TABLE IF NOT EXISTS menzhenxinxi (
  id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  keshibianhao varchar(200) DEFAULT NULL COMMENT '科室编号',
  keshileixing varchar(200) DEFAULT NULL COMMENT '科室类型',
  yishixingming longtext COMMENT '医师姓名',
  zhicheng varchar(200) DEFAULT NULL COMMENT '职称',
  zhuanyetezhang longtext COMMENT '专业特长',
  guahaofei int(11) DEFAULT NULL COMMENT '挂号费',
  xiangqing longtext COMMENT '详情',
  zhibanbiao longtext COMMENT '值班表',
  	upian varchar(200) DEFAULT NULL COMMENT '图片',
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='门诊信息';
