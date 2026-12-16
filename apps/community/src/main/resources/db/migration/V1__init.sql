-- ============================================
-- V1__init.sql — community-service
-- 原始表: guanyuwomen, news, config
-- ============================================

CREATE TABLE IF NOT EXISTS guanyuwomen (
  id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  yiyuanmingcheng varchar(200) DEFAULT NULL COMMENT '医院名称',
  yiyuandizhi varchar(200) DEFAULT NULL COMMENT '医院地址',
  yiyuanjianjie longtext COMMENT '医院简介',
  keshijieshao longtext COMMENT '科室介绍',
  lianxidianhua varchar(200) DEFAULT NULL COMMENT '联系电话',
  yiyuanyouxiang varchar(200) DEFAULT NULL COMMENT '医院邮箱',
  xiangqing longtext COMMENT '详情',
  yiyuantupian varchar(200) DEFAULT NULL COMMENT '医院图片',
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='关于我们';

CREATE TABLE IF NOT EXISTS 
ews (
  id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  	itle varchar(200) NOT NULL COMMENT '标题',
  introduction longtext COMMENT '简介',
  picture varchar(200) NOT NULL COMMENT '图片',
  content longtext NOT NULL COMMENT '内容',
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统公告';

CREATE TABLE IF NOT EXISTS config (
  id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  
ame varchar(100) NOT NULL COMMENT '配置参数名称',
  alue varchar(100) DEFAULT NULL COMMENT '配置参数值',
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='配置文件';
