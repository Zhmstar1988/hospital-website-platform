-- ============================================
-- V1__init.sql — prescription-service
-- 原始表: yishikaiyao, jiaofeiqingdan
-- ============================================

CREATE TABLE IF NOT EXISTS yishikaiyao (
  id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  zhanghao varchar(200) DEFAULT NULL COMMENT '账号',
  xingming varchar(200) DEFAULT NULL COMMENT '姓名',
  keshibianhao varchar(200) DEFAULT NULL COMMENT '科室编号',
  keshileixing varchar(200) DEFAULT NULL COMMENT '科室类型',
  yaopinmingcheng varchar(200) DEFAULT NULL COMMENT '药品名称',
  yaopinleixing varchar(200) DEFAULT NULL COMMENT '药品类型',
  shuliang int(11) DEFAULT NULL COMMENT '数量',
  uyongjiliang varchar(200) DEFAULT NULL COMMENT '服用剂量',
  uyongzhouqi varchar(200) DEFAULT NULL COMMENT '服用周期',
  eizhu longtext COMMENT '备注',
  yishigonghao varchar(200) DEFAULT NULL COMMENT '医师工号',
  yishixingming varchar(200) DEFAULT NULL COMMENT '医师姓名',
  yaopinid bigint(20) DEFAULT NULL COMMENT '关联药品ID (运行时扩展)',
  PRIMARY KEY (id),
  KEY idx_zhanghao (zhanghao),
  KEY idx_yishigonghao (yishigonghao)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='医师开药';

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
  UNIQUE KEY uk_feiyongbianhao (eiyongbianhao),
  KEY idx_zhanghao (zhanghao)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='缴费清单';
