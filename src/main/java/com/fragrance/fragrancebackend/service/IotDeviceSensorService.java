package com.fragrance.fragrancebackend.service;

import com.fragrance.fragrancebackend.model.vo.fragrance.IotDeviceSensor;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

/**
* @author brave
* @description 针对表【iot_device_sensor(生产车间IoT设备传感器数据)】的数据库操作Service
* @createDate 2025-09-21 20:58:19
*/
public interface IotDeviceSensorService extends IService<IotDeviceSensor> {

    List<Map<String, Object>> getLatestSensorData();

}
