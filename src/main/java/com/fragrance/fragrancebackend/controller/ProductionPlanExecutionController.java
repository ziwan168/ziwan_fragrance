package com.fragrance.fragrancebackend.controller;

import com.fragrance.fragrancebackend.common.BaseResponse;
import com.fragrance.fragrancebackend.common.ResultUtils;
import com.fragrance.fragrancebackend.service.ProductionPlanExecutionService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/production")
public class ProductionPlanExecutionController {

    @Resource
    private ProductionPlanExecutionService productionService;

    // 仪表盘数据
    @GetMapping("/dashboard")
    public BaseResponse<List<Map<String, Object>>> getDashboardData() {
        List<Map<String, Object>> list = productionService.getDashboardData();
        return ResultUtils.success(list);
    }

    // 某条生产线折线图数据
    @GetMapping("/line-trend")
    public BaseResponse<List<Map<String, Object>>> getLineTrend(@RequestParam String lineName) {
        List<Map<String, Object>> list = productionService.getLineTrendData(lineName);
        return ResultUtils.success(list);
    }
}
