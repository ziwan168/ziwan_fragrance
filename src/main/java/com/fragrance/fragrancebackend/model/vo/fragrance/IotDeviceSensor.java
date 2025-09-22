package com.fragrance.fragrancebackend.model.vo.fragrance;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 * 生产车间IoT设备传感器数据
 * @TableName iot_device_sensor
 */
@TableName(value ="iot_device_sensor")
@Data
public class IotDeviceSensor implements Serializable {
    /**
     * 自增主键
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 设备ID
     */
    private String deviceId;

    /**
     * 参数
     */
    private String parameter;

    /**
     * 数值
     */
    private BigDecimal value;

    /**
     * 单位
     */
    private String unit;

    /**
     * 时间戳
     */
    private Date ts;

    /**
     * 正常范围
     */
    private String normalRange;

    /**
     * 状态
     */
    private String status;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}