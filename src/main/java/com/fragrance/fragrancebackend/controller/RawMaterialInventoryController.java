package com.fragrance.fragrancebackend.controller;

import com.fragrance.fragrancebackend.common.BaseResponse;
import com.fragrance.fragrancebackend.common.ResultUtils;
import com.fragrance.fragrancebackend.service.RawMaterialInventoryService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/raw-material")
public class RawMaterialInventoryController {

    @Resource
    private RawMaterialInventoryService inventoryService;

    // 双 Y 轴折线图数据
    @GetMapping("/trend")
    public BaseResponse<List<Map<String, Object>>> getStockCostTrend(@RequestParam String materialId) {
        List<Map<String, Object>> list = inventoryService.getStockCostTrend(materialId);
        return ResultUtils.success(list);
    }

    // 最新库存数据（可用于仪表盘或表格）
    @GetMapping("/latest")
    public BaseResponse<List<Map<String, Object>>> getLatestInventory() {
        List<Map<String, Object>> list = inventoryService.getLatestInventory();
        return ResultUtils.success(list);
    }
}
