# 全渠道库存管理系统（Omni-Channel WMS）

[![License](https://img.shields.io/badge/License-MIT-blue.svg)]()
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.1-blue.svg)]()
[![JDK-17](https://img.shields.io/badge/JDK-17-green.svg)]()
[![Vue](https://img.shields.io/badge/Vue-3.x-brightgreen.svg)]()
[![Element Plus](https://img.shields.io/badge/Element%20Plus-2.x-blue.svg)]()

> 本项目为本科毕业设计，基于 RuoYi-Vue-Plus 框架二次开发的**全渠道库存管理系统**，在原 WMS 仓库管理功能基础上，完整扩展了多渠道库存管理、数据可视化大屏、库存预警、并发安全等企业级特性。

---

## 系统功能总览

| 模块 | 功能描述 | 状态 |
|------|---------|------|
| 数据可视化大屏 | 仓库/渠道/SKU/预警实时统计，折线/柱状/饼图展示 | ✅ |
| 渠道管理 | 支持线上电商、线下门店、直播电商、批发渠道等多渠道管理 | ✅ |
| 仓库管理 | 多仓库基础数据维护 | ✅ |
| 商品管理 | 商品分类、品牌、SKU（含库存预警阈值）管理 | ✅ |
| 往来单位 | 客户/供应商信息管理 | ✅ |
| 入库管理 | 采购入库/退货入库/外协入库，含网页打印 | ✅ |
| 出库管理 | 销售出库/调拨出库/外协出库，含网页打印 | ✅ |
| 移库管理 | 跨仓移库，含源/目标仓库一致性校验 | ✅ |
| 盘库管理 | 库存盘点，支持暂存/完成/作废 | ✅ |
| 库存看板 | 实时库存数量，按仓库/商品/SKU多维度查看 | ✅ |
| 库存预警 | 自动检测低于 min_quantity 阈值的 SKU，大屏实时展示 | ✅ |
| 库存记录 | 全量出入库流水记录，可追溯 | ✅ |

---

## 技术栈

### 后端

| 技术 | 版本 | 说明 |
|------|------|------|
| Java | 17 | 主开发语言 |
| Spring Boot | 3.1.x | Web 框架 |
| MyBatis-Plus | 3.5.x | ORM 框架（BaseMapperPlus 扩展） |
| Sa-Token | 1.x | 权限认证（替代 Spring Security） |
| Redis | 6+ | 缓存、会话管理 |
| MySQL | 8.0 | 主数据库（行锁 FOR UPDATE 并发控制） |
| Swagger / SpringDoc | 3.x | 接口文档 |
| MapStruct (linpeilie) | 1.x | @AutoMapper 实体自动映射 |

### 前端

| 技术 | 版本 | 说明 |
|------|------|------|
| Vue | 3.x | 前端框架 |
| Vite | 4.x | 构建工具 |
| Element Plus | 2.x | UI 组件库 |
| Pinia | 2.x | 状态管理 |
| ECharts | 5.x | 数据可视化图表 |
| Axios | 1.x | HTTP 请求 |
| 百度地图 GL | - | 大屏地图展示 |

---

## 项目结构

```
全渠道库存管理系统/
├── 全渠道WMS后端/                  # Spring Boot 后端
│   ├── ruoyi-admin-wms/            # 主业务模块
│   │   ├── controller/             # REST 接口层
│   │   │   ├── ChannelController   # 渠道管理接口
│   │   │   ├── WmsStatisticsController # 统计大屏接口
│   │   │   └── ...
│   │   ├── service/                # 业务逻辑层
│   │   │   ├── ChannelService      # 渠道业务（唯一性校验）
│   │   │   ├── InventoryService    # 库存业务（SELECT FOR UPDATE 并发锁）
│   │   │   ├── WmsStatisticsService
│   │   │   └── ...
│   │   ├── mapper/                 # 数据访问层
│   │   │   ├── ChannelMapper
│   │   │   ├── WmsStatisticsMapper # 复杂统计 SQL
│   │   │   └── ...
│   │   ├── domain/
│   │   │   ├── entity/             # 数据库实体（@TableName）
│   │   │   ├── bo/                 # 业务对象（@AutoMapper + 校验注解）
│   │   │   └── vo/                 # 视图对象（@AutoMapper + @ExcelProperty）
│   │   └── resources/
│   │       ├── mapper/wms/         # MyBatis XML（复杂 JOIN 查询）
│   │       ├── application.yml
│   │       └── application-dev.yml # ⚠️ 本地配置（含数据库密码，勿提交）
│   ├── script/sql/
│   │   ├── wms.sql                 # 主库表结构
│   │   └── wms_supplement.sql      # 补充：渠道表、预警字段、字典、菜单
│   └── src/test/                   # 单元测试
│       ├── InventoryLogicTest      # 库存扣减/增加逻辑测试（10个用例）
│       └── ChannelLogicTest        # 渠道校验逻辑测试（4个用例）
│
└── RuoYi-WMS-VUE-master/          # Vue3 前端（建议手动重命名为"全渠道WMS前端"）
    ├── src/
    │   ├── api/wms/
    │   │   ├── channel.js          # 渠道 CRUD 接口
    │   │   ├── statistics.js       # 统计大屏接口
    │   │   └── ...
    │   └── views/
    │       ├── dashboard/dashboard.vue  # 数据可视化大屏（已接入真实数据）
    │       └── wms/basic/channel/      # 渠道管理页面
```

---

## 快速启动

### 1. 数据库初始化

```sql
-- 第一步：执行主库表结构
source script/sql/wms.sql;

-- 第二步：执行补充脚本（渠道表、预警字段、字典数据、菜单）
source script/sql/wms_supplement.sql;
```

### 2. 后端配置

```bash
# 复制配置模板（首次使用）
cp ruoyi-admin-wms/src/main/resources/application-dev.yml.example \
   ruoyi-admin-wms/src/main/resources/application-dev.yml

# 修改 application-dev.yml 中的数据库连接、Redis 配置
```

### 3. 启动后端

```bash
# 方式一：Maven 命令
mvn spring-boot:run -pl ruoyi-admin-wms

# 方式二：IDE 中运行 RuoYiApplication.java 主类
```

### 4. 启动前端

```bash
cd RuoYi-WMS-VUE-master

# 安装依赖（首次）
npm install

# 启动开发服务器
npm run dev
```

访问地址：`http://localhost:80`  
默认账号：`admin / admin123`

---

## 数据库设计

| 表名 | 说明 |
|------|------|
| wms_warehouse | 仓库表 |
| wms_channel | **渠道表**（线上/线下/直播/批发，本项目新增） |
| wms_item | 商品主表 |
| wms_item_sku | SKU 表（含 `min_quantity` 库存预警阈值，本项目新增） |
| wms_item_category | 商品分类 |
| wms_brand | 品牌 |
| wms_merchant | 往来单位（客户/供应商） |
| wms_receipt_order | 入库单 |
| wms_receipt_order_detail | 入库单明细 |
| wms_shipment_order | 出库单 |
| wms_shipment_order_detail | 出库单明细 |
| wms_movement_order | 移库单 |
| wms_movement_order_detail | 移库单明细 |
| wms_check_order | 盘库单 |
| wms_check_order_detail | 盘库单明细 |
| wms_inventory | 库存主表（并发安全：SELECT FOR UPDATE） |
| wms_inventory_record | 库存流水记录 |

---

## 安全设计

### 并发控制

库存扣减/增加操作均在 `@Transactional` 事务内使用 `SELECT FOR UPDATE` 行级锁，防止高并发场景下的超卖问题：

```java
// InventoryService.subtract() / add()
LambdaQueryWrapper<Inventory> wrapper = ...;
wrapper.last("FOR UPDATE");  // 行锁，事务提交前其他线程阻塞
Inventory inventory = inventoryMapper.selectOne(wrapper);
```

### 配置安全

- `application-dev.yml` 已加入 `.gitignore`，敏感配置不入库
- 提供 `application-dev.yml.example` 模板供团队共享
- 生产部署请使用专用数据库账户（非 root），并修改所有默认密码

### 权限控制

| 权限标识 | 说明 |
|---------|------|
| `wms:channel:list` | 渠道查询/导出 |
| `wms:channel:edit` | 渠道新增/修改/删除 |
| `wms:statistics:overview` | 统计大屏查看 |

---

## 系统截图

> 大屏展示实时仓库数量、渠道数量、库存预警、出入库流水等核心指标

- 数据可视化大屏
- 渠道管理列表
- 库存预警信息
- 入库/出库管理
- 库存看板

---

## 本科毕业设计说明

本系统在开源 RuoYi-WMS 基础上完成以下创新性扩展：

1. **全渠道管理**：设计并实现渠道实体（Channel），支持线上电商、线下门店、直播电商、批发渠道等五种渠道类型，填补原系统"全渠道"功能空白
2. **数据可视化大屏**：对接真实后端统计接口，展示仓库总数、渠道总数、SKU种类、库存预警、今日出入库等实时数据（原系统均为硬编码假数据）
3. **库存预警机制**：在 SKU 层添加 `min_quantity` 预警阈值，系统自动检测低库存 SKU 并在大屏实时告警
4. **并发安全**：通过数据库行级锁（SELECT FOR UPDATE）解决高并发下的库存超卖问题
5. **移库校验增强**：添加源/目标仓库一致性、数量正值、必填字段等多重业务校验
6. **单元测试**：编写14个纯逻辑单元测试覆盖核心业务场景

---

## 开源协议

MIT License — 遵循开源协议在项目中保留协议文件即可
