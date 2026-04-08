-- ============================================================
-- 全渠道库存管理系统 - 补充SQL脚本
-- 说明：在执行完 wms.sql 后执行此脚本
-- 包含：渠道管理表、库存预警字段、字典数据
-- ============================================================

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- 1. 渠道管理表 wms_channel
-- ----------------------------
DROP TABLE IF EXISTS `wms_channel`;
CREATE TABLE `wms_channel` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '渠道ID',
  `channel_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '渠道编号',
  `channel_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '渠道名称',
  `channel_type` tinyint(4) NOT NULL DEFAULT 1 COMMENT '渠道类型（1=线上电商 2=线下门店 3=直播电商 4=批发渠道 5=其他）',
  `status` tinyint(1) NOT NULL DEFAULT 1 COMMENT '状态（0=禁用 1=启用）',
  `contact_person` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '负责人',
  `mobile` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系电话',
  `address` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '渠道地址',
  `warehouse_id` bigint(20) NULL DEFAULT NULL COMMENT '关联仓库ID',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(3) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(3) NULL DEFAULT NULL COMMENT '更新时间',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0=未删除 2=已删除）',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `uk_channel_code` (`channel_code`)
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '全渠道-渠道管理表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- 渠道初始化数据
-- ----------------------------
INSERT INTO `wms_channel` VALUES (1, 'CH001', '天猫旗舰店', 1, 1, '张三', '13800000001', '淘宝天猫平台', NULL, '天猫官方旗舰店', 'admin', NOW(), 'admin', NOW(), '0');
INSERT INTO `wms_channel` VALUES (2, 'CH002', '京东自营店', 1, 1, '李四', '13800000002', '京东平台', NULL, '京东POP自营店铺', 'admin', NOW(), 'admin', NOW(), '0');
INSERT INTO `wms_channel` VALUES (3, 'CH003', '上海线下门店', 2, 1, '王五', '13800000003', '上海市静安区南京西路123号', NULL, '上海旗舰线下门店', 'admin', NOW(), 'admin', NOW(), '0');
INSERT INTO `wms_channel` VALUES (4, 'CH004', '抖音直播间', 3, 1, '赵六', '13800000004', '抖音电商平台', NULL, '抖音官方直播渠道', 'admin', NOW(), 'admin', NOW(), '0');
INSERT INTO `wms_channel` VALUES (5, 'CH005', '华东批发市场', 4, 1, '钱七', '13800000005', '上海市松江区批发市场B区', NULL, '华东区域批发渠道', 'admin', NOW(), 'admin', NOW(), '0');

-- ----------------------------
-- 2. 给 wms_item_sku 添加库存预警字段
-- ----------------------------
ALTER TABLE `wms_item_sku`
  ADD COLUMN IF NOT EXISTS `min_quantity` decimal(20, 2) NULL DEFAULT NULL COMMENT '库存预警数量（低于此值触发预警）' AFTER `selling_price`;

-- ----------------------------
-- 3. 字典类型：渠道类型
-- ----------------------------
INSERT INTO `sys_dict_type` (`dict_id`, `dict_name`, `dict_type`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`)
VALUES (100, '渠道类型', 'channel_type', '0', 'admin', NOW(), '', NULL, '全渠道-渠道类型字典');

-- ----------------------------
-- 4. 字典数据：渠道类型
-- ----------------------------
INSERT INTO `sys_dict_data` (`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`)
VALUES
  (1001, 1, '线上电商', '1', 'channel_type', '', 'primary', 'N', '0', 'admin', NOW(), '', NULL, '淘宝/天猫/拼多多等电商平台'),
  (1002, 2, '线下门店', '2', 'channel_type', '', 'success', 'N', '0', 'admin', NOW(), '', NULL, '实体线下门店'),
  (1003, 3, '直播电商', '3', 'channel_type', '', 'warning', 'N', '0', 'admin', NOW(), '', NULL, '抖音/快手/淘宝直播'),
  (1004, 4, '批发渠道', '4', 'channel_type', '', 'info', 'N', '0', 'admin', NOW(), '', NULL, '批发商/代理商'),
  (1005, 5, '其他', '5', 'channel_type', '', 'danger', 'N', '0', 'admin', NOW(), '', NULL, '其他销售渠道');

-- ----------------------------
-- 5. 菜单数据：渠道管理
-- ----------------------------
-- 渠道管理菜单（挂在基础数据下，假设基础数据菜单ID为100，请根据实际情况调整parent_id）
INSERT INTO `sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`)
VALUES
  (2000, '渠道管理', 0, 5, 'channel', NULL, NULL, 1, 0, 'M', '0', '0', '', 'shopping', 'admin', NOW(), '', NULL, '渠道管理目录'),
  (2001, '渠道列表', 2000, 1, 'list', 'wms/basic/channel/index', NULL, 1, 0, 'C', '0', '0', 'wms:channel:list', 'list', 'admin', NOW(), '', NULL, '渠道列表页面'),
  (2002, '渠道新增', 2001, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'wms:channel:edit', '#', 'admin', NOW(), '', NULL, '渠道新增按钮'),
  (2003, '渠道修改', 2001, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'wms:channel:edit', '#', 'admin', NOW(), '', NULL, '渠道修改按钮'),
  (2004, '渠道删除', 2001, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'wms:channel:edit', '#', 'admin', NOW(), '', NULL, '渠道删除按钮'),
  (2005, '数据统计', 2000, 2, 'statistics', 'wms/statistics/index', NULL, 1, 0, 'C', '0', '0', 'wms:statistics:overview', 'chart', 'admin', NOW(), '', NULL, '数据统计大屏权限');

SET FOREIGN_KEY_CHECKS = 1;
