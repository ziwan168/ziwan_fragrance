package com.fragrance.fragrancebackend.service;

import com.fragrance.fragrancebackend.model.entity.RawMaterialInventory;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

/**
* @author brave
* @description 针对表【raw_material_inventory(原料采购与库存水平数据)】的数据库操作Service
* @createDate 2025-09-21 20:37:59
*/
public interface RawMaterialInventoryService extends IService<RawMaterialInventory> {


    List<Map<String, Object>> getStockCostTrend(String materialId);
    List<Map<String, Object>> getLatestInventory();
}
