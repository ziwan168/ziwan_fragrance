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
 * 生产计划与实际执行数据
 * @TableName production_plan_execution
 */
@TableName(value ="production_plan_execution")
@Data
public class ProductionPlanExecution implements Serializable {
    /**
     * 自增主键
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 生产线
     */
    private String lineName;

    /**
     * 产品ID
     */
    private String productId;

    /**
     * 日期
     */
    private Date dateDt;

    /**
     * 计划产量
     */
    private Integer plannedOutput;

    /**
     * 实际产量
     */
    private Integer actualOutput;

    /**
     * 停机时间(分钟)
     */
    private Integer downtimeMin;

    /**
     * 停机原因
     */
    private String downtimeReason;

    /**
     * 设备综合效率(OEE)%
     */
    private BigDecimal oee;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}