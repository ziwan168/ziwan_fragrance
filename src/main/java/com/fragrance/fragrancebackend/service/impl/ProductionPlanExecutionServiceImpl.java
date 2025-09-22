package com.fragrance.fragrancebackend.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fragrance.fragrancebackend.model.entity.ProductionPlanExecution;
import com.fragrance.fragrancebackend.service.ProductionPlanExecutionService;
import com.fragrance.fragrancebackend.mapper.ProductionPlanExecutionMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
* @author brave
* &#064;description  针对表【production_plan_execution(生产计划与实际执行数据)】的数据库操作Service实现
* &#064;createDate  2025-09-21 20:16:34
 */
@Service
public class ProductionPlanExecutionServiceImpl extends ServiceImpl<ProductionPlanExecutionMapper, ProductionPlanExecution>
    implements ProductionPlanExecutionService{

    @Resource
    private ProductionPlanExecutionMapper productionPlanExecutionMapper;


    @Override
    public List<Map<String, Object>> getDashboardData() {
        return productionPlanExecutionMapper.getDashboardData();
    }

    @Override
    public List<Map<String, Object>> getLineTrendData(String lineName) {
        return productionPlanExecutionMapper.getLineTrendData(lineName);
    }
}




