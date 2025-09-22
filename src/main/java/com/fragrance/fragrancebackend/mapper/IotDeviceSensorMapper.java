package com.fragrance.fragrancebackend.mapper;

import com.fragrance.fragrancebackend.model.vo.fragrance.IotDeviceSensor;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
* @author brave
* &#064;description  针对表【iot_device_sensor(生产车间IoT设备传感器数据)】的数据库操作Mapper
* &#064;createDate  2025-09-21 20:58:19
* &#064;Entity  com.fragrance.fragrancebackend.model.vo.fragrance.IotDeviceSensor
 */
public interface IotDeviceSensorMapper extends BaseMapper<IotDeviceSensor> {


    @Select("""
        SELECT t1.device_id AS deviceId,
               t1.parameter,
               t1.value,
               t1.unit,
               t1.ts,
               t1.normal_range AS normalRange,
               t1.status
        FROM iot_device_sensor t1
        INNER JOIN (
            SELECT device_id, parameter, MAX(ts) AS max_ts
            FROM iot_device_sensor
            GROUP BY device_id, parameter
        ) t2
        ON t1.device_id = t2.device_id AND t1.parameter = t2.parameter AND t1.ts = t2.max_ts
        ORDER BY t1.device_id, t1.parameter
    """)
    List<Map<String, Object>> getLatestSensorData();

}




