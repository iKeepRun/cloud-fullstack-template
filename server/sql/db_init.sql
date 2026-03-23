-- Database: cloud_template
-- Description: Enterprise Backend Project Template Database

CREATE DATABASE IF NOT EXISTS `cloud_template` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `cloud_template`;

-- ----------------------------
-- Table structure: sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    `username` varchar(50) NOT NULL COMMENT '用户名',
    `password` varchar(100) NOT NULL COMMENT '密码',
    `nickname` varchar(50) DEFAULT NULL COMMENT '昵称',
    `email` varchar(100) DEFAULT NULL COMMENT '邮箱',
    `phone` varchar(20) DEFAULT NULL COMMENT '手机号',
    `avatar` varchar(255) DEFAULT NULL COMMENT '头像URL',
    `status` tinyint NOT NULL DEFAULT 1 COMMENT '状态: 0-禁用 1-正常',
    `del_flag` tinyint NOT NULL DEFAULT 0 COMMENT '删除标志: 0-未删除 1-已删除',
    `create_by` bigint DEFAULT NULL COMMENT '创建者',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by` bigint DEFAULT NULL COMMENT '更新者',
    `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`),
    KEY `idx_phone` (`phone`),
    KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统用户表';

-- ----------------------------
-- Table structure: sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '角色ID',
    `role_name` varchar(50) NOT NULL COMMENT '角色名称',
    `role_key` varchar(50) NOT NULL COMMENT '角色权限字符串',
    `role_sort` int NOT NULL DEFAULT 0 COMMENT '显示顺序',
    `status` tinyint NOT NULL DEFAULT 1 COMMENT '状态: 0-禁用 1-正常',
    `del_flag` tinyint NOT NULL DEFAULT 0 COMMENT '删除标志: 0-未删除 1-已删除',
    `create_by` bigint DEFAULT NULL COMMENT '创建者',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by` bigint DEFAULT NULL COMMENT '更新者',
    `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_role_key` (`role_key`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统角色表';

-- ----------------------------
-- Table structure: sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `user_id` bigint NOT NULL COMMENT '用户ID',
    `role_id` bigint NOT NULL COMMENT '角色ID',
    `create_by` bigint DEFAULT NULL COMMENT '创建者',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_role_id` (`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户角色关联表';

-- ----------------------------
-- Table structure: sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '菜单ID',
    `menu_name` varchar(50) NOT NULL COMMENT '菜单名称',
    `parent_id` bigint NOT NULL DEFAULT 0 COMMENT '父菜单ID',
    `order_num` int NOT NULL DEFAULT 0 COMMENT '显示顺序',
    `path` varchar(200) DEFAULT NULL COMMENT '路由地址',
    `component` varchar(255) DEFAULT NULL COMMENT '组件路径',
    `menu_type` char(1) NOT NULL DEFAULT 'C' COMMENT '菜单类型: M-目录 C-菜单 F-按钮',
    `visible` tinyint NOT NULL DEFAULT 1 COMMENT '状态: 0-隐藏 1-显示',
    `status` tinyint NOT NULL DEFAULT 1 COMMENT '状态: 0-禁用 1-正常',
    `perms` varchar(100) DEFAULT NULL COMMENT '权限标识',
    `icon` varchar(100) DEFAULT NULL COMMENT '菜单图标',
    `del_flag` tinyint NOT NULL DEFAULT 0 COMMENT '删除标志: 0-未删除 1-已删除',
    `create_by` bigint DEFAULT NULL COMMENT '创建者',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by` bigint DEFAULT NULL COMMENT '更新者',
    `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统菜单表';

-- ----------------------------
-- Table structure: demo_product
-- ----------------------------
DROP TABLE IF EXISTS `demo_product`;
CREATE TABLE `demo_product` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '商品ID',
    `name` varchar(100) NOT NULL COMMENT '商品名称',
    `category` varchar(50) DEFAULT NULL COMMENT '商品分类',
    `price` decimal(10,2) NOT NULL COMMENT '价格',
    `stock` int NOT NULL DEFAULT 0 COMMENT '库存',
    `description` varchar(500) DEFAULT NULL COMMENT '商品描述',
    `image_url` varchar(255) DEFAULT NULL COMMENT '商品图片',
    `status` tinyint NOT NULL DEFAULT 1 COMMENT '状态: 0-下架 1-上架',
    `del_flag` tinyint NOT NULL DEFAULT 0 COMMENT '删除标志: 0-未删除 1-已删除',
    `create_by` bigint DEFAULT NULL COMMENT '创建者',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by` bigint DEFAULT NULL COMMENT '更新者',
    `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_category` (`category`),
    KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='示例商品表';

-- ----------------------------
-- Table structure: demo_order
-- ----------------------------
DROP TABLE IF EXISTS `demo_order`;
CREATE TABLE `demo_order` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '订单ID',
    `order_no` varchar(50) NOT NULL COMMENT '订单编号',
    `user_id` bigint NOT NULL COMMENT '用户ID',
    `total_amount` decimal(10,2) NOT NULL COMMENT '订单总金额',
    `status` tinyint NOT NULL DEFAULT 1 COMMENT '订单状态: 1-待支付 2-已支付 3-已发货 4-已完成 5-已取消',
    `remark` varchar(255) DEFAULT NULL COMMENT '订单备注',
    `del_flag` tinyint NOT NULL DEFAULT 0 COMMENT '删除标志: 0-未删除 1-已删除',
    `create_by` bigint DEFAULT NULL COMMENT '创建者',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by` bigint DEFAULT NULL COMMENT '更新者',
    `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_order_no` (`order_no`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='示例订单表';

-- ----------------------------
-- Table structure: demo_order_item
-- ----------------------------
DROP TABLE IF EXISTS `demo_order_item`;
CREATE TABLE `demo_order_item` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '订单项ID',
    `order_id` bigint NOT NULL COMMENT '订单ID',
    `product_id` bigint NOT NULL COMMENT '商品ID',
    `product_name` varchar(100) NOT NULL COMMENT '商品名称',
    `price` decimal(10,2) NOT NULL COMMENT '商品价格',
    `quantity` int NOT NULL DEFAULT 1 COMMENT '购买数量',
    `subtotal` decimal(10,2) NOT NULL COMMENT '小计金额',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    KEY `idx_order_id` (`order_id`),
    KEY `idx_product_id` (`product_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='示例订单项表';

-- ----------------------------
-- Table structure: sys_file
-- ----------------------------
DROP TABLE IF EXISTS `sys_file`;
CREATE TABLE `sys_file` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '文件ID',
    `file_name` varchar(255) NOT NULL COMMENT '文件名称',
    `original_name` varchar(255) NOT NULL COMMENT '原始文件名',
    `file_path` varchar(500) NOT NULL COMMENT '文件路径',
    `file_size` bigint NOT NULL COMMENT '文件大小(字节)',
    `file_type` varchar(50) DEFAULT NULL COMMENT '文件类型/MIME类型',
    `bucket_name` varchar(100) NOT NULL COMMENT '存储桶名称',
    `access_url` varchar(500) NOT NULL COMMENT '访问URL',
    `status` tinyint NOT NULL DEFAULT 1 COMMENT '状态: 0-禁用 1-正常',
    `del_flag` tinyint NOT NULL DEFAULT 0 COMMENT '删除标志: 0-未删除 1-已删除',
    `create_by` bigint DEFAULT NULL COMMENT '创建者',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by` bigint DEFAULT NULL COMMENT '更新者',
    `update_time`datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_bucket_name` (`bucket_name`),
    KEY `idx_del_flag` (`del_flag`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='文件管理表';

-- ----------------------------
-- Initialize data - Default admin user (password: admin123)
-- ----------------------------
INSERT INTO `sys_user` (`username`, `password`, `nickname`, `email`, `phone`, `status`, `del_flag`, `create_by`) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', '系统管理员', 'admin@example.com', '13800138000', 1, 0, 0);

-- ----------------------------
-- Initialize data - Demo products
-- ----------------------------
INSERT INTO `demo_product` (`name`, `category`, `price`, `stock`, `description`, `status`, `del_flag`, `create_by`) VALUES
('MacBook Pro 14英寸', '电子产品', 14999.00, 50, 'Apple M3 Pro芯片，18GB内存', 1, 0, 1),
('iPhone 15 Pro Max', '电子产品', 9999.00, 100, 'A17 Pro芯片，256GB存储', 1, 0, 1),
('AirPods Pro 2', '电子产品', 1899.00, 200, '主动降噪，USB-C充电盒', 1, 0, 1),
('iPad Pro 12.9英寸', '电子产品', 8999.00, 30, 'M2芯片，128GB存储', 1, 0, 1),
('Apple Watch Ultra 2', '电子产品', 6499.00, 80, '钛金属表壳，S9芯片', 1, 0, 1),
('机械键盘', '办公设备', 399.00, 150, 'Cherry青轴，RGB背光', 1, 0, 1),
('无线鼠标', '办公设备', 129.00, 200, '蓝牙5.0，2400DPI', 1, 0, 1),
('4K显示器', '办公设备', 1999.00, 40, '27英寸，IPS面板', 1, 0, 1);

