package com.fragrance.fragrancebackend.service;

import com.fragrance.fragrancebackend.model.entity.RawMaterialCostAvailability;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fragrance.fragrancebackend.model.vo.fragrance.MaterialScatterVO;

import java.util.List;

/**
* @author brave
* @description 针对表【raw_material_cost_availability(原料成本与可用性数据)】的数据库操作Service
* @createDate 2025-09-21 17:29:20
*/
public interface RawMaterialCostAvailabilityService extends IService<RawMaterialCostAvailability> {

    List<MaterialScatterVO> getScatterData();

}
