package com.fragrance.fragrancebackend.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Data;

/**
 * 原料成本与可用性数据
 * @TableName raw_material_cost_availability
 */
@TableName(value ="raw_material_cost_availability")
@Data
public class RawMaterialCostAvailability implements Serializable {
    /**
     * 自增主键
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 原料ID
     */
    private String materialId;

    /**
     * 原料名称
     */
    private String materialName;

    /**
     * 供应商
     */
    private String supplier;

    /**
     * 当前价格
     */
    private BigDecimal currentPrice;

    /**
     * 可用性
     */
    private String availability;

    /**
     * 价格趋势
     */
    private String priceTrend;

    /**
     * 交货周期(天)
     */
    private Integer leadTimeDays;

    /**
     * 季节性影响
     */
    private String seasonalImpact;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}