package com.fragrance.fragrancebackend.model.vo.fragrance;

import lombok.Data;
import java.io.Serializable;

@Data
public class ScatterPointVO implements Serializable {
    private Double x;              // 原料成本 (current_price)
    private Integer y;             // 交货周期 (lead_time_days)
    private String availability;   // 可用性
    private String trend;          // 价格趋势
}
