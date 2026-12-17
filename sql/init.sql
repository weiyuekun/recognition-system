-- ============================================================
-- 学生识别度考核管理系统 数据库初始化脚本
-- 版本：v0.2.0（登录与权限）
-- 执行：mysql -uroot -p < init.sql
-- ============================================================

CREATE DATABASE IF NOT EXISTS recognition_db
    DEFAULT CHARACTER SET utf8mb4
    COLLATE utf8mb4_general_ci;

USE recognition_db;

DROP TABLE IF EXISTS sys_user;
DROP TABLE IF EXISTS sys_department;

-- ------------------------------------------------------------
-- 部门表：对应试卷表 3-1 学校机构编码列表
-- ------------------------------------------------------------
CREATE TABLE sys_department (
    dept_id     BIGINT       NOT NULL AUTO_INCREMENT COMMENT '部门主键',
    dept_code   VARCHAR(10)  NOT NULL                COMMENT '部门编号（机构编码）',
    dept_name   VARCHAR(50)  NOT NULL                COMMENT '部门名称',
    dept_type   TINYINT      NOT NULL                COMMENT '部门类别：1 党政部门，2 教学部门',
    remark      VARCHAR(100) DEFAULT NULL            COMMENT '说明',
    PRIMARY KEY (dept_id),
    UNIQUE KEY uk_dept_code (dept_code)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '部门信息表';

-- ------------------------------------------------------------
-- 用户表：系统管理员与辅导员共用，靠 role 区分角色
-- 密码存储规则：SHA-256("recognition$" + 明文)，64 位小写十六进制
-- ------------------------------------------------------------
CREATE TABLE sys_user (
    user_id     BIGINT       NOT NULL AUTO_INCREMENT COMMENT '用户主键',
    account     VARCHAR(30)  NOT NULL                COMMENT '登录账号：管理员为 admin，辅导员为工号',
    user_name   VARCHAR(50)  NOT NULL                COMMENT '姓名',
    password    VARCHAR(64)  NOT NULL                COMMENT '密码散列值',
    role        VARCHAR(20)  NOT NULL                COMMENT '角色：ADMIN 系统管理员，COUNSELOR 辅导员',
    dept_id     BIGINT       DEFAULT NULL            COMMENT '所属部门',
    phone       VARCHAR(20)  DEFAULT NULL            COMMENT '手机号（找回密码用）',
    status      TINYINT      NOT NULL DEFAULT 1      COMMENT '状态：1 启用，0 停用',
    create_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (user_id),
    UNIQUE KEY uk_account (account),
    KEY idx_dept (dept_id),
    CONSTRAINT fk_user_dept FOREIGN KEY (dept_id) REFERENCES sys_department (dept_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '用户信息表';

-- ------------------------------------------------------------
-- 基础数据：部门（试卷表 3-1）
-- ------------------------------------------------------------
INSERT INTO sys_department (dept_code, dept_name, dept_type, remark) VALUES
('20700', '学生工作处',             1, '党政部门'),
('23100', '宝石与艺术设计学院',     2, NULL),
('23200', '外国语学院',             2, NULL),
('23300', '经济学院',               2, NULL),
('23400', '管理学院',               2, NULL),
('23500', '机械与资源工程学院',     2, NULL),
('23600', '食品与制药工程学院',     2, NULL),
('23700', '教师教育学院',           2, NULL),
('23800', '电子信息与人工智能学院', 2, NULL);

-- ------------------------------------------------------------
-- 基础数据：用户（初始密码统一为 123456）
-- ------------------------------------------------------------
INSERT INTO sys_user (account, user_name, password, role, dept_id, phone) VALUES
('admin',    '系统管理员', '595fc8d1a438351370d4f2fad35810e6120673f4beec8fb278d6c816dd48abd1', 'ADMIN',     1, '13800000000'),
('T2023001', '黄晓梅',     '595fc8d1a438351370d4f2fad35810e6120673f4beec8fb278d6c816dd48abd1', 'COUNSELOR', 9, '13877010001'),
('T2023002', '李国强',     '595fc8d1a438351370d4f2fad35810e6120673f4beec8fb278d6c816dd48abd1', 'COUNSELOR', 9, '13877010002'),
('T2023003', '覃丽娟',     '595fc8d1a438351370d4f2fad35810e6120673f4beec8fb278d6c816dd48abd1', 'COUNSELOR', 5, '13877010003');
