package com.fragrance.fragrancebackend.mapper;

import com.fragrance.fragrancebackend.model.entity.ProductionPlanExecution;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
* @author brave
* &#064;description  针对表【production_plan_execution(生产计划与实际执行数据)】的数据库操作Mapper
* &#064;createDate  2025-09-21 20:16:34
* &#064;Entity  com.fragrance.fragrancebackend.model.entity.ProductionPlanExecution
 */
public interface ProductionPlanExecutionMapper extends BaseMapper<ProductionPlanExecution> {


    @Select("SELECT line_name AS lineName, date_dt AS dateDt, SUM(planned_output) AS plannedOutput, " +
            "SUM(actual_output) AS actualOutput, round(AVG(oee),2) AS oee " +
            "FROM production_plan_execution " +
            "GROUP BY line_name, date_dt " +
            "ORDER BY line_name, date_dt")
    List<Map<String, Object>> getDashboardData();

    @Select("SELECT line_name AS lineName, date_dt AS dateDt, planned_output AS plannedOutput, actual_output AS actualOutput, oee " +
            "FROM production_plan_execution " +
            "WHERE line_name = #{lineName} " +
            "ORDER BY date_dt")
    List<Map<String, Object>> getLineTrendData(String lineName);
}




