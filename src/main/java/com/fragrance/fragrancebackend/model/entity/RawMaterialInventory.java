package com.fragrance.fragrancebackend.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 * 原料采购与库存水平数据
 * @TableName raw_material_inventory
 */
@TableName(value ="raw_material_inventory")
@Data
public class RawMaterialInventory implements Serializable {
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
     * 当前库存(kg)
     */
    private BigDecimal currentStock;

    /**
     * 再订购水平(kg)
     */
    private BigDecimal reorderLevel;

    /**
     * 单位成本
     */
    private BigDecimal unitCost;

    /**
     * 最后采购日期
     */
    private Date lastPurchaseDate;

    /**
     * 交货周期(天)
     */
    private Integer leadTimeDays;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}