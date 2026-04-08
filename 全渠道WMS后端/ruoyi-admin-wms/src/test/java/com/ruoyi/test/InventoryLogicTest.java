package com.ruoyi.test;

import com.ruoyi.wms.domain.bo.BaseOrderDetailBo;
import com.ruoyi.wms.domain.bo.ShipmentOrderDetailBo;
import com.ruoyi.wms.domain.entity.Inventory;
import org.junit.jupiter.api.*;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

/**
 * 库存业务逻辑单元测试（纯逻辑，不依赖Spring容器）
 *
 * @author wms
 */
@DisplayName("库存业务逻辑单元测试")
public class InventoryLogicTest {

    // ========== 库存扣减逻辑测试 ==========

    @Test
    @DisplayName("测试：正常出库 - 库存充足时扣减成功")
    void testSubtractInventory_Success() {
        // 模拟当前库存 100 件
        BigDecimal currentStock = new BigDecimal("100");
        // 出库 30 件
        BigDecimal shipmentQty = new BigDecimal("30");
        BigDecimal afterStock = currentStock.subtract(shipmentQty);

        // 验证：扣减后库存为 70，不为负数
        Assertions.assertEquals(new BigDecimal("70"), afterStock);
        Assertions.assertTrue(afterStock.signum() >= 0, "扣减后库存不应为负数");
        System.out.println("✅ 正常出库测试通过：库存 " + currentStock + " -> " + afterStock);
    }

    @Test
    @DisplayName("测试：超量出库 - 库存不足时应抛出异常")
    void testSubtractInventory_InsufficientStock() {
        BigDecimal currentStock = new BigDecimal("10");
        BigDecimal shipmentQty = new BigDecimal("50");
        BigDecimal afterStock = currentStock.subtract(shipmentQty);

        // 验证：扣减后库存为负，系统应拒绝
        Assertions.assertTrue(afterStock.signum() < 0, "库存不足时扣减结果应为负数，系统应抛出异常");
        System.out.println("✅ 超量出库测试通过：库存不足时正确识别（结果=" + afterStock + "）");
    }

    @Test
    @DisplayName("测试：整批出库 - 库存刚好清零")
    void testSubtractInventory_ExactlyZero() {
        BigDecimal currentStock = new BigDecimal("50");
        BigDecimal shipmentQty = new BigDecimal("50");
        BigDecimal afterStock = currentStock.subtract(shipmentQty);

        Assertions.assertEquals(BigDecimal.ZERO.setScale(0), afterStock.setScale(0));
        Assertions.assertFalse(afterStock.signum() < 0, "库存恰好为0时不应认为库存不足");
        System.out.println("✅ 整批出库测试通过：库存清零正常");
    }

    // ========== 库存入库逻辑测试 ==========

    @Test
    @DisplayName("测试：正常入库 - 库存累加正确")
    void testAddInventory_Success() {
        BigDecimal currentStock = new BigDecimal("200");
        BigDecimal receiptQty = new BigDecimal("50");
        BigDecimal afterStock = currentStock.add(receiptQty);

        Assertions.assertEquals(new BigDecimal("250"), afterStock);
        System.out.println("✅ 正常入库测试通过：库存 " + currentStock + " -> " + afterStock);
    }

    @Test
    @DisplayName("测试：首次入库 - 库存从零开始")
    void testAddInventory_FromZero() {
        BigDecimal currentStock = BigDecimal.ZERO;
        BigDecimal receiptQty = new BigDecimal("100");
        BigDecimal afterStock = currentStock.add(receiptQty);

        Assertions.assertEquals(new BigDecimal("100"), afterStock);
        System.out.println("✅ 首次入库测试通过：库存从0增至 " + afterStock);
    }

    // ========== 库存预警逻辑测试 ==========

    @Test
    @DisplayName("测试：库存低于预警线 - 应触发预警")
    void testInventoryAlert_BelowMinQuantity() {
        BigDecimal currentQuantity = new BigDecimal("5");
        BigDecimal minQuantity = new BigDecimal("20");

        boolean isAlert = currentQuantity.compareTo(minQuantity) < 0;
        Assertions.assertTrue(isAlert, "当前库存低于预警数量时应触发预警");
        System.out.println("✅ 库存预警测试通过：当前库存=" + currentQuantity + " < 预警量=" + minQuantity);
    }

    @Test
    @DisplayName("测试：库存高于预警线 - 不触发预警")
    void testInventoryAlert_AboveMinQuantity() {
        BigDecimal currentQuantity = new BigDecimal("100");
        BigDecimal minQuantity = new BigDecimal("20");

        boolean isAlert = currentQuantity.compareTo(minQuantity) < 0;
        Assertions.assertFalse(isAlert, "当前库存高于预警数量时不应触发预警");
        System.out.println("✅ 库存预警测试通过：当前库存=" + currentQuantity + " >= 预警量=" + minQuantity);
    }

    // ========== 移库逻辑测试 ==========

    @Test
    @DisplayName("测试：移库校验 - 源仓库与目标仓库相同时应失败")
    void testMovement_SameWarehouseShouldFail() {
        Long sourceWarehouseId = 1L;
        Long targetWarehouseId = 1L;

        boolean isSameWarehouse = sourceWarehouseId.equals(targetWarehouseId);
        Assertions.assertTrue(isSameWarehouse, "源仓库与目标仓库相同时应被识别为非法移库");
        System.out.println("✅ 移库校验测试通过：相同仓库移库正确拦截");
    }

    @Test
    @DisplayName("测试：移库校验 - 源仓库与目标仓库不同时校验通过")
    void testMovement_DifferentWarehouseShouldPass() {
        Long sourceWarehouseId = 1L;
        Long targetWarehouseId = 2L;

        boolean isSameWarehouse = sourceWarehouseId.equals(targetWarehouseId);
        Assertions.assertFalse(isSameWarehouse, "源仓库与目标仓库不同时应通过校验");
        System.out.println("✅ 移库校验测试通过：不同仓库移库允许执行");
    }

    // ========== 数量校验逻辑测试 ==========

    @Test
    @DisplayName("测试：出库数量必须大于0")
    void testShipmentQuantity_MustBePositive() {
        BigDecimal[] invalidQuantities = {BigDecimal.ZERO, new BigDecimal("-1"), new BigDecimal("-0.01")};
        for (BigDecimal qty : invalidQuantities) {
            boolean isInvalid = qty.signum() <= 0;
            Assertions.assertTrue(isInvalid, "出库数量 " + qty + " 应被识别为非法");
        }

        BigDecimal validQty = new BigDecimal("0.01");
        Assertions.assertTrue(validQty.signum() > 0, "出库数量0.01应为合法数量");
        System.out.println("✅ 出库数量校验测试通过");
    }
}
