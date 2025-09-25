package com.fragrance.fragrancebackend.controller;

import com.fragrance.fragrancebackend.common.BaseResponse;
import com.fragrance.fragrancebackend.common.ResultUtils;
import com.fragrance.fragrancebackend.model.vo.fragrance.MaterialScatterVO;
import com.fragrance.fragrancebackend.service.RawMaterialCostAvailabilityService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/rawMaterial")
public class RawMaterialController {

    @Resource
    private RawMaterialCostAvailabilityService rawMaterialCostAvailabilityService;

    /**
     * 获取原料成本 availability 折线图数据
     * @return
     */
    @GetMapping("/material/scatter")
    public BaseResponse<List<MaterialScatterVO>> getScatterChartData() {
        List<MaterialScatterVO> result = rawMaterialCostAvailabilityService.getScatterData();
        return ResultUtils.success(result);
    }
}