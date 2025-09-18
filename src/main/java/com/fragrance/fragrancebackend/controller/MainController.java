package com.fragrance.fragrancebackend.controller;

import com.fragrance.fragrancebackend.common.BaseResponse;
import com.fragrance.fragrancebackend.common.ResultUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class MainController {


    /**
     * 测试接口
     *
     * @return BaseResponse<String>
     */
    @GetMapping("/health")
    public BaseResponse<String> health() {

        return ResultUtils.success("成功");


    }


}
