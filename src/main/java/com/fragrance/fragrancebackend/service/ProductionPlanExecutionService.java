package com.fragrance.fragrancebackend.service;

import com.fragrance.fragrancebackend.model.entity.ProductionPlanExecution;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

/**
* @author brave
* @description 针对表【production_plan_execution(生产计划与实际执行数据)】的数据库操作Service
* @createDate 2025-09-21 20:16:34
*/
public interface ProductionPlanExecutionService extends IService<ProductionPlanExecution> {

    List<Map<String, Object>> getDashboardData();




    List<Map<String, Object>> getLineTrendData(String lineName);

}
