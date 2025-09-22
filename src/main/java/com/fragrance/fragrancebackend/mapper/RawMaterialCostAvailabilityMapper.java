package com.fragrance.fragrancebackend.mapper;

import com.fragrance.fragrancebackend.model.entity.RawMaterialCostAvailability;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
* @author brave
* &#064;description  针对表【raw_material_cost_availability(原料成本与可用性数据)】的数据库操作Mapper
* &#064;createDate  2025-09-21 17:29:20
* &#064;Entity  com.fragrance.fragrancebackend.model.entity.RawMaterialCostAvailability
 */
public interface RawMaterialCostAvailabilityMapper extends BaseMapper<RawMaterialCostAvailability> {

    @Select("SELECT material_id, material_name, supplier, current_price, availability, price_trend, lead_time_days " +
            "FROM raw_material_cost_availability")
    List<RawMaterialCostAvailability> getAllMaterials();
}




