-- =============================================
-- 仓库管理系统 数据库建库脚本（完整版）
-- DB: warehouse_db
-- 一次执行即可建库建表 + 插入所有初始数据
-- =============================================

DROP DATABASE IF EXISTS warehouse_db;
CREATE DATABASE warehouse_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

USE warehouse_db;

-- ----------------------------
-- 用户表
-- ----------------------------
CREATE TABLE sys_user (
  id          BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
  username    VARCHAR(50) UNIQUE COMMENT '登录用户名',
  password    VARCHAR(100) COMMENT '登录密码（明文，课程设计用）',
  real_name   VARCHAR(50) COMMENT '真实姓名',
  role        VARCHAR(20) DEFAULT 'admin' COMMENT '角色',
  create_time DATETIME COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统用户表';

-- ----------------------------
-- 仓库表
-- ----------------------------
CREATE TABLE warehouse (
  id          BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
  name        VARCHAR(50) NOT NULL COMMENT '仓库名称（如A仓、B仓）',
  type        VARCHAR(50) COMMENT '仓库类型（如数码产品仓、办公用品仓）',
  address     VARCHAR(200) COMMENT '仓库地址',
  remark      VARCHAR(255) COMMENT '备注',
  create_time DATETIME COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='仓库表';

-- ----------------------------
-- 商品表
-- ----------------------------
CREATE TABLE product (
  id           BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
  code         VARCHAR(50) COMMENT '商品编码',
  name         VARCHAR(100) COMMENT '商品名称',
  category     VARCHAR(50) COMMENT '商品分类',
  unit         VARCHAR(20) COMMENT '单位',
  price        DECIMAL(10,2) COMMENT '单价',
  remark       VARCHAR(255) COMMENT '备注',
  image        VARCHAR(255) COMMENT '商品图片URL',
  warehouse_id BIGINT COMMENT '所属仓库ID',
  create_time  DATETIME COMMENT '创建时间',
  UNIQUE KEY uk_product_code (code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品表';

-- ----------------------------
-- 库存表
-- ----------------------------
CREATE TABLE inventory (
  product_id  BIGINT PRIMARY KEY COMMENT '商品ID',
  quantity    INT DEFAULT 0 COMMENT '库存数量',
  update_time DATETIME COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='库存表';

-- ----------------------------
-- 入库记录表
-- ----------------------------
CREATE TABLE in_stock (
  id          BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
  order_no    VARCHAR(50) COMMENT '入库单号',
  product_id  BIGINT COMMENT '商品ID',
  quantity    INT COMMENT '入库数量',
  operator    VARCHAR(50) COMMENT '操作人',
  remark      VARCHAR(255) COMMENT '备注',
  create_time DATETIME COMMENT '创建时间',
  deleted     TINYINT DEFAULT 0 COMMENT '逻辑删除 0正常 1删除'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='入库记录表';

-- ----------------------------
-- 出库记录表
-- ----------------------------
CREATE TABLE out_stock (
  id          BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
  order_no    VARCHAR(50) COMMENT '出库单号',
  product_id  BIGINT COMMENT '商品ID',
  quantity    INT COMMENT '出库数量',
  operator    VARCHAR(50) COMMENT '操作人',
  remark      VARCHAR(255) COMMENT '备注',
  create_time DATETIME COMMENT '创建时间',
  status      VARCHAR(20) DEFAULT 'pending' COMMENT '审核状态：pending待审核/approved已审核/rejected已驳回',
  deleted     TINYINT DEFAULT 0 COMMENT '逻辑删除 0正常 1删除'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='出库记录表';

-- ----------------------------
-- 供应商表
-- ----------------------------
CREATE TABLE supplier (
  id          BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
  name        VARCHAR(100) COMMENT '供应商名称',
  contact     VARCHAR(50) COMMENT '联系人',
  phone       VARCHAR(20) COMMENT '联系电话',
  address     VARCHAR(200) COMMENT '地址',
  remark      VARCHAR(255) COMMENT '备注',
  create_time DATETIME COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='供应商表';

-- ----------------------------
-- 商品-供应商关联表
-- ----------------------------
CREATE TABLE product_supplier (
  id          BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
  product_id  BIGINT COMMENT '商品ID',
  supplier_id BIGINT COMMENT '供应商ID'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品-供应商关联表';

-- =============================================
-- 初始数据
-- =============================================

-- 用户
INSERT INTO sys_user(username, password, real_name, role, create_time) VALUES
('admin', '123456', '系统管理员', 'admin', NOW()),
('zhangsan', '123456', '张三', 'user', NOW());

-- 仓库
INSERT INTO warehouse(name, type, address, remark, create_time) VALUES
('A仓', '数码产品仓', '郑州市金水区科技市场1号', '主营数码电子产品存储', NOW()),
('B仓', '办公用品仓', '郑州市二七区办公大道88号', '主营办公用品存储', NOW()),
('C仓', '食品仓', '郑州市管城回族区食品工业园', '主营食品类存储', NOW());

-- 商品（前3个属于A仓，后2个属于B仓）
INSERT INTO product(code, name, category, unit, price, remark, image, warehouse_id, create_time) VALUES
('SM-001', '笔记本电脑', '数码电子', '台', 5999.00, '联想小新Pro16', NULL, 1, NOW()),
('SP-001', '鼠标', '数码配件', '个', 89.00, '无线静音鼠标', NULL, 1, NOW()),
('SP-002', '键盘', '数码配件', '个', 199.00, '机械键盘青轴', NULL, 1, NOW()),
('CC-001', 'U盘', '存储设备', '个', 65.00, '64G USB3.0', NULL, 2, NOW()),
('SM-002', '显示器', '数码电子', '台', 1299.00, '27英寸 2K 高清', NULL, 2, NOW());

-- 库存（与上面5个商品对应）
INSERT INTO inventory(product_id, quantity, update_time) VALUES
(1, 50, NOW()),
(2, 200, NOW()),
(3, 150, NOW()),
(4, 300, NOW()),
(5, 30, NOW());

-- 供应商
INSERT INTO supplier(name, contact, phone, address, remark, create_time) VALUES
('联想供应商', '李经理', '13800000001', '北京市海淀区中关村', '联想品牌授权商', NOW()),
('戴尔供应商', '王经理', '13800000002', '上海市浦东新区', '戴尔品牌授权商', NOW());
