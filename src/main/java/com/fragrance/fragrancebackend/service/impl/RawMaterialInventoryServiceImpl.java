package com.fragrance.fragrancebackend.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fragrance.fragrancebackend.model.entity.RawMaterialInventory;
import com.fragrance.fragrancebackend.service.RawMaterialInventoryService;
import com.fragrance.fragrancebackend.mapper.RawMaterialInventoryMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
* @author brave
* &#064;description  针对表【raw_material_inventory(原料采购与库存水平数据)】的数据库操作Service实现
* &#064;createDate  2025-09-21 20:37:59
 */
@Service
public class RawMaterialInventoryServiceImpl extends ServiceImpl<RawMaterialInventoryMapper, RawMaterialInventory>
    implements RawMaterialInventoryService{

    @Resource
    private RawMaterialInventoryMapper rawMaterialInventoryMapper;

    @Override
    public List<Map<String, Object>> getStockCostTrend(String materialId) {
        return rawMaterialInventoryMapper.getStockCostTrend(materialId);
    }

    @Override
    public List<Map<String, Object>> getLatestInventory() {
        return rawMaterialInventoryMapper.getLatestInventory();
    }
}




