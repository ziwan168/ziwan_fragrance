package com.fragrance.fragrancebackend.mapper;

import com.fragrance.fragrancebackend.model.entity.RawMaterialInventory;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
* @author brave
* &#064;description  针对表【raw_material_inventory(原料采购与库存水平数据)】的数据库操作Mapper
* &#064;createDate  2025-09-21 20:37:59
* &#064;Entity  com.fragrance.fragrancebackend.model.entity.RawMaterialInventory
 */
public interface RawMaterialInventoryMapper extends BaseMapper<RawMaterialInventory> {


    // 查询库存和成本的时间序列数据
    @Select("SELECT material_name AS materialName, last_purchase_date AS lastPurchaseDate, " +
            "current_stock AS currentStock, unit_cost AS unitCost " +
            "FROM raw_material_inventory " +
            "WHERE material_id = #{materialId} " +
            "ORDER BY last_purchase_date")
    List<Map<String, Object>> getStockCostTrend(String materialId);

    // 可按供应商汇总最新库存和成本
    @Select("SELECT supplier, material_name AS materialName, current_stock AS currentStock, unit_cost AS unitCost, last_purchase_date AS lastPurchaseDate " +
            "FROM raw_material_inventory " +
            "WHERE last_purchase_date = (SELECT MAX(last_purchase_date) FROM raw_material_inventory r2 WHERE r2.material_id = raw_material_inventory.material_id) " +
            "ORDER BY supplier")
    List<Map<String, Object>> getLatestInventory();
}




