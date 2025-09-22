package com.fragrance.fragrancebackend.model.vo.fragrance;

import lombok.Data;
import java.io.Serializable;
import java.util.List;

@Data
public class MaterialScatterVO implements Serializable {
    private String materialId;
    private String materialName;
    private String supplier;
    private List<ScatterPointVO> scatterData;

    // 回归结果
    private Double slope;      // 斜率
    private Double intercept;  // 截距
    private Double r2;         // 拟合优度
}
