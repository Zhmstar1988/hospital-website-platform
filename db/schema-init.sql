-- ============================================
-- schema-init.sql — Docker Compose 自动执行
-- 创建所有微服务独立数据库
-- ============================================
CREATE DATABASE IF NOT EXISTS hospital_auth DEFAULT CHARSET utf8mb4;
CREATE DATABASE IF NOT EXISTS hospital_user DEFAULT CHARSET utf8mb4;
CREATE DATABASE IF NOT EXISTS hospital_department DEFAULT CHARSET utf8mb4;
CREATE DATABASE IF NOT EXISTS hospital_appointment DEFAULT CHARSET utf8mb4;
CREATE DATABASE IF NOT EXISTS hospital_prescription DEFAULT CHARSET utf8mb4;
CREATE DATABASE IF NOT EXISTS hospital_pharmacy DEFAULT CHARSET utf8mb4;
CREATE DATABASE IF NOT EXISTS hospital_payment DEFAULT CHARSET utf8mb4;
CREATE DATABASE IF NOT EXISTS hospital_medical DEFAULT CHARSET utf8mb4;
CREATE DATABASE IF NOT EXISTS hospital_community DEFAULT CHARSET utf8mb4;
CREATE DATABASE IF NOT EXISTS hospital_config DEFAULT CHARSET utf8mb4;
CREATE DATABASE IF NOT EXISTS hospital_seata DEFAULT CHARSET utf8mb4;
CREATE DATABASE IF NOT EXISTS hospital_ops DEFAULT CHARSET utf8mb4;
