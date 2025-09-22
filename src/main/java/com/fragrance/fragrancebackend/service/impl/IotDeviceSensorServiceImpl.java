package com.fragrance.fragrancebackend.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fragrance.fragrancebackend.model.vo.fragrance.IotDeviceSensor;
import com.fragrance.fragrancebackend.service.IotDeviceSensorService;
import com.fragrance.fragrancebackend.mapper.IotDeviceSensorMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
* @author brave
* @description 针对表【iot_device_sensor(生产车间IoT设备传感器数据)】的数据库操作Service实现
* @createDate 2025-09-21 20:58:19
*/
@Service
public class IotDeviceSensorServiceImpl extends ServiceImpl<IotDeviceSensorMapper, IotDeviceSensor>
    implements IotDeviceSensorService{

    @Resource
    private IotDeviceSensorMapper iotDeviceSensorMapper;


    @Override
    public List<Map<String, Object>> getLatestSensorData() {
        return iotDeviceSensorMapper.getLatestSensorData();
    }
}




