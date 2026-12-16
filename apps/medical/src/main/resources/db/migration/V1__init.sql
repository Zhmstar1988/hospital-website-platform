-- ============================================
-- V1__init.sql — medical-service
-- 原始表: tijianbaogao
-- ============================================

CREATE TABLE IF NOT EXISTS 	ijianbaogao (
  id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  zhanghao varchar(200) DEFAULT NULL COMMENT '账号',
  xingming varchar(200) DEFAULT NULL COMMENT '姓名',
  keshibianhao varchar(200) DEFAULT NULL COMMENT '科室编号',
  keshileixing varchar(200) DEFAULT NULL COMMENT '科室类型',
  	ijianxiangmu varchar(200) DEFAULT NULL COMMENT '体检项目',
  jiancejieguo longtext COMMENT '检测结果',
  	ijianshijian datetime DEFAULT NULL COMMENT '体检时间',
  yichangxiangmu longtext COMMENT '异常项目',
  aogaoshijian datetime DEFAULT NULL COMMENT '报告时间',
  yishigonghao varchar(200) DEFAULT NULL COMMENT '医师工号',
  yishixingming varchar(200) DEFAULT NULL COMMENT '医师姓名',
  PRIMARY KEY (id),
  KEY idx_zhanghao (zhanghao)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='体检报告';
