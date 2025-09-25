package com.fragrance.fragrancebackend.controller;

import com.fragrance.fragrancebackend.common.BaseResponse;
import com.fragrance.fragrancebackend.common.ResultUtils;
import com.fragrance.fragrancebackend.service.IotDeviceSensorService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/iot")
public class IotDeviceSensorController {

    @Resource
    private IotDeviceSensorService iotDeviceSensorService;

    /**
     * 获取最新的传感器数据
     *
     * @return 最新的传感器数据
     */
    @GetMapping("/latest-sensor-data")
    public BaseResponse<List<Map<String, Object>>> getLatestSensorData() {
        List<Map<String, Object>> result = iotDeviceSensorService.getLatestSensorData();
        return ResultUtils.success(result);
    }
}
