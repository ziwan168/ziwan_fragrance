package com.fragrance.fragrancebackend.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fragrance.fragrancebackend.model.entity.RawMaterialCostAvailability;
import com.fragrance.fragrancebackend.model.vo.fragrance.MaterialScatterVO;
import com.fragrance.fragrancebackend.model.vo.fragrance.ScatterPointVO;
import com.fragrance.fragrancebackend.service.RawMaterialCostAvailabilityService;
import com.fragrance.fragrancebackend.mapper.RawMaterialCostAvailabilityMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
* @author brave
* &#064;description  针对表【raw_material_cost_availability(原料成本与可用性数据)】的数据库操作Service实现
* &#064;createDate  2025-09-21 17:29:20
 */
@Service
public class RawMaterialCostAvailabilityServiceImpl extends ServiceImpl<RawMaterialCostAvailabilityMapper, RawMaterialCostAvailability>
    implements RawMaterialCostAvailabilityService{

    @Resource
    private RawMaterialCostAvailabilityMapper rawMaterialCostAvailabilityMapper;


    public List<MaterialScatterVO> getScatterData() {
        List<RawMaterialCostAvailability> allData = rawMaterialCostAvailabilityMapper.getAllMaterials();

        // 按 material_id 分组
        Map<String, List<RawMaterialCostAvailability>> grouped = allData.stream()
                .collect(Collectors.groupingBy(RawMaterialCostAvailability::getMaterialId));

        List<MaterialScatterVO> result = new ArrayList<>();

        for (Map.Entry<String, List<RawMaterialCostAvailability>> entry : grouped.entrySet()) {
            List<RawMaterialCostAvailability> materialList = entry.getValue();
            MaterialScatterVO vo = new MaterialScatterVO();
            vo.setMaterialId(materialList.get(0).getMaterialId());
            vo.setMaterialName(materialList.get(0).getMaterialName());
            vo.setSupplier(materialList.get(0).getSupplier());

            // 转换 scatter 点数据
            List<ScatterPointVO> scatterPoints = materialList.stream().
                    map(m -> {
                ScatterPointVO sp = new ScatterPointVO();
                sp.setX(m.getCurrentPrice().doubleValue());
                sp.setY(m.getLeadTimeDays());
                sp.setAvailability(m.getAvailability());
                sp.setTrend(m.getPriceTrend());
                return sp;
            }).collect(Collectors.toList());

            vo.setScatterData(scatterPoints);

            // 计算回归线
            computeRegression(vo);

            result.add(vo);
        }

        return result;
    }

    /**
     * 计算回归线 (y = a*x + b) + R²
     */
    private void computeRegression(MaterialScatterVO vo) {
        List<ScatterPointVO> data = vo.getScatterData();
        if (data.size() < 2) {
            vo.setSlope(0.0);
            vo.setIntercept(0.0);
            vo.setR2(0.0);
            return;
        }

        int n = data.size();
        double sumX = 0, sumY = 0, sumXY = 0, sumX2 = 0, sumY2 = 0;

        for (ScatterPointVO p : data) {
            double x = p.getX();
            double y = p.getY();
            sumX += x;
            sumY += y;
            sumXY += x * y;
            sumX2 += x * x;
            sumY2 += y * y;
        }

        double slope = (n * sumXY - sumX * sumY) / (n * sumX2 - sumX * sumX);
        double intercept = (sumY - slope * sumX) / n;

        // R²
        double ssTot = 0, ssRes = 0;
        double meanY = sumY / n;
        for (ScatterPointVO p : data) {
            double yPred = slope * p.getX() + intercept;
            ssRes += Math.pow(p.getY() - yPred, 2);
            ssTot += Math.pow(p.getY() - meanY, 2);
        }
        double r2 = 1 - ssRes / ssTot;

        vo.setSlope(slope);
        vo.setIntercept(intercept);
        vo.setR2(r2);
    }
}







