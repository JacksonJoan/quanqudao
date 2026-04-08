-- ============================================================
-- 全渠道库存管理系统 - 全渠道分仓改造 增量SQL脚本
-- 说明：在执行完 wms.sql 和 wms_supplement.sql 后执行此脚本
-- 核心改造：单库存 -> 全渠道分仓库存
-- ============================================================

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ============================================================
-- 一、仓库表扩展：添加仓库类型、地址、负责人等字段
-- ============================================================
ALTER TABLE `wms_warehouse`
  ADD COLUMN `warehouse_type` tinyint(4) NULL DEFAULT 1 COMMENT '仓库类型（1=总仓 2=门店仓 3=临时仓 4=前置仓）' AFTER `warehouse_name`,
  ADD COLUMN `address` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '仓库地址' AFTER `warehouse_type`,
  ADD COLUMN `contact_person` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '负责人' AFTER `address`,
  ADD COLUMN `mobile` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系电话' AFTER `contact_person`,
  ADD COLUMN `status` tinyint(1) NULL DEFAULT 1 COMMENT '状态（0=停用 1=启用）' AFTER `mobile`;

-- 更新现有仓库数据，设置仓库类型
UPDATE `wms_warehouse` SET `warehouse_type` = 1, `status` = 1 WHERE `warehouse_type` IS NULL;

-- ============================================================
-- 二、库存表扩展：添加渠道ID字段，实现多渠道库存
-- ============================================================
ALTER TABLE `wms_inventory`
  ADD COLUMN `channel_id` bigint(20) NULL DEFAULT NULL COMMENT '所属渠道（关联wms_channel表，NULL表示共享库存）' AFTER `warehouse_id`;

-- 添加索引：加速按渠道+仓库+SKU的联合查询
ALTER TABLE `wms_inventory`
  ADD INDEX `idx_channel_warehouse_sku` (`channel_id`, `warehouse_id`, `sku_id`);

-- ============================================================
-- 三、更新渠道类型字典：支持更多电商平台
-- ============================================================
-- 先删除旧的渠道类型字典数据（如果存在）
DELETE FROM `sys_dict_data` WHERE `dict_type` = 'channel_type';
DELETE FROM `sys_dict_type` WHERE `dict_type` = 'channel_type';

-- 重新插入渠道类型字典
INSERT INTO `sys_dict_type` (`dict_id`, `dict_name`, `dict_type`, `status`, `create_by`, `create_time`, `remark`)
VALUES (100, '渠道类型', 'channel_type', '1', 'admin', NOW(), '全渠道-渠道类型字典');

INSERT INTO `sys_dict_data` (`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `remark`)
VALUES
  (1001, 1, '线上商城', '1', 'channel_type', '', 'primary', 'N', '1', 'admin', NOW(), '自营线上商城'),
  (1002, 2, '线下门店', '2', 'channel_type', '', 'success', 'N', '1', 'admin', NOW(), '实体线下门店'),
  (1003, 3, '淘宝', '3', 'channel_type', '', 'warning', 'N', '1', 'admin', NOW(), '淘宝/天猫平台'),
  (1004, 4, '京东', '4', 'channel_type', '', 'info', 'N', '1', 'admin', NOW(), '京东平台'),
  (1005, 5, '自营小程序', '5', 'channel_type', '', 'primary', 'N', '1', 'admin', NOW(), '微信/支付宝小程序'),
  (1006, 6, '拼多多', '6', 'channel_type', '', 'warning', 'N', '1', 'admin', NOW(), '拼多多平台'),
  (1007, 7, '抖音', '7', 'channel_type', '', 'danger', 'N', '1', 'admin', NOW(), '抖音电商/直播'),
  (1008, 8, '其他第三方', '8', 'channel_type', '', 'info', 'N', '1', 'admin', NOW(), '其他第三方渠道');

-- ============================================================
-- 四、仓库类型字典
-- ============================================================
INSERT INTO `sys_dict_type` (`dict_id`, `dict_name`, `dict_type`, `status`, `create_by`, `create_time`, `remark`)
VALUES (101, '仓库类型', 'warehouse_type', '1', 'admin', NOW(), '全渠道-仓库类型字典');

INSERT INTO `sys_dict_data` (`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `remark`)
VALUES
  (1101, 1, '总仓', '1', 'warehouse_type', '', 'primary', 'Y', '1', 'admin', NOW(), '中心总仓/主仓库'),
  (1102, 2, '门店仓', '2', 'warehouse_type', '', 'success', 'N', '1', 'admin', NOW(), '线下门店仓库'),
  (1103, 3, '临时仓', '3', 'warehouse_type', '', 'warning', 'N', '1', 'admin', NOW(), '临时/活动仓库'),
  (1104, 4, '前置仓', '4', 'warehouse_type', '', 'info', 'N', '1', 'admin', NOW(), '前置仓/城市仓');

-- ============================================================
-- 五、更新渠道初始化数据（匹配新的类型编码）
-- ============================================================
DELETE FROM `wms_channel` WHERE `id` <= 10;

INSERT INTO `wms_channel` (`id`, `channel_code`, `channel_name`, `channel_type`, `status`, `contact_person`, `mobile`, `address`, `warehouse_id`, `remark`, `create_by`, `create_time`, `update_by`, `update_time`)
VALUES
  (1, 'CH001', '官方线上商城', 1, 1, '张三', '13800000001', '线上平台', NULL, '自营官方商城', 'admin', NOW(), 'admin', NOW()),
  (2, 'CH002', '上海旗舰门店', 2, 1, '李四', '13800000002', '上海市静安区南京西路123号', NULL, '上海线下旗舰门店', 'admin', NOW(), 'admin', NOW()),
  (3, 'CH003', '天猫旗舰店', 3, 1, '王五', '13800000003', '淘宝天猫平台', NULL, '天猫官方旗舰店', 'admin', NOW(), 'admin', NOW()),
  (4, 'CH004', '京东自营店', 4, 1, '赵六', '13800000004', '京东平台', NULL, '京东POP自营店铺', 'admin', NOW(), 'admin', NOW()),
  (5, 'CH005', '微信小程序商城', 5, 1, '钱七', '13800000005', '微信小程序', NULL, '自营微信小程序', 'admin', NOW(), 'admin', NOW()),
  (6, 'CH006', '拼多多旗舰店', 6, 1, '孙八', '13800000006', '拼多多平台', NULL, '拼多多官方店铺', 'admin', NOW(), 'admin', NOW()),
  (7, 'CH007', '抖音直播间', 7, 1, '周九', '13800000007', '抖音电商平台', NULL, '抖音官方直播渠道', 'admin', NOW(), 'admin', NOW());

-- ============================================================
-- 六、更新仓库初始数据（设置仓库类型）
-- ============================================================
UPDATE `wms_warehouse` SET `warehouse_type` = 1, `address` = '苏州工业园区', `status` = 1 WHERE `warehouse_name` = '苏州园区';
UPDATE `wms_warehouse` SET `warehouse_type` = 1, `address` = '常熟市', `status` = 1 WHERE `warehouse_name` = '常熟冷链仓';
UPDATE `wms_warehouse` SET `warehouse_type` = 2, `address` = '苏州吴江区', `status` = 1 WHERE `warehouse_name` = '吴江仓';

-- ============================================================
-- 七、渠道管理菜单（挂在基础资料下 parent_id=1808758090157985794）
-- ============================================================
-- 先检查是否存在，避免重复插入
INSERT IGNORE INTO `sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query_param`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`)
VALUES
  (2001, '渠道管理', 1808758090157985794, 5, 'channel', 'wms/basic/channel/index', NULL, 1, 0, 'C', '1', '1', 'wms:channel:list', 'documentation', 'admin', NOW(), '', NULL, '渠道管理菜单'),
  (2002, '渠道查询', 2001, 1, '', NULL, NULL, 0, 0, 'F', '1', '1', 'wms:channel:list', '#', 'admin', NOW(), '', NULL, '渠道查询按钮'),
  (2003, '渠道编辑', 2001, 2, '', NULL, NULL, 0, 0, 'F', '1', '1', 'wms:channel:edit', '#', 'admin', NOW(), '', NULL, '渠道编辑按钮');

SET FOREIGN_KEY_CHECKS = 1;
