package com.fragrance.fragrancebackend.controller;

import cn.hutool.core.util.ObjUtil;
import com.fragrance.fragrancebackend.common.BaseResponse;
import com.fragrance.fragrancebackend.common.ResultUtils;
import com.fragrance.fragrancebackend.exception.ErrorCode;
import com.fragrance.fragrancebackend.exception.ThrowUtils;
import com.fragrance.fragrancebackend.model.dto.UserLoginRequest;
import com.fragrance.fragrancebackend.model.dto.UserRegisterRequest;
import com.fragrance.fragrancebackend.model.entity.User;
import com.fragrance.fragrancebackend.model.vo.UserLoginVO;
import com.fragrance.fragrancebackend.service.UserService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {


    @Resource
    private UserService userService;


    /**
     * 用户注册
     *
     * @param userRegisterRequest
     * @return
     */
    @PostMapping("/register")
    public BaseResponse<Long> userRegister(@RequestBody UserRegisterRequest userRegisterRequest) {
        ThrowUtils.throwIf(ObjUtil.isNull(userRegisterRequest), ErrorCode.PARAM_ERROR);
        Long result = userService.userRegister(userRegisterRequest);
        return ResultUtils.success(result);
    }

    /**
     * 用户登录
     *
     * @param userLoginRequest
     * @param request
     */
    @PostMapping("/login")
    public BaseResponse<UserLoginVO> userLogin(@RequestBody UserLoginRequest userLoginRequest, HttpServletRequest request) {
        ThrowUtils.throwIf(ObjUtil.isNull(userLoginRequest), ErrorCode.PARAM_ERROR);
        UserLoginVO userLoginVO = userService.userLogin(userLoginRequest, request);
        return ResultUtils.success(userLoginVO);
    }

    /**
     * 获取当前登录用户
     *
     * @param request
     * @return
     */
    @GetMapping("/get/login")
    public BaseResponse<UserLoginVO> getLoginUser(HttpServletRequest request) {
        User loginUser = userService.getLoginUser(request);
        return ResultUtils.success(userService.getLoginUserVO(loginUser));
    }


    /**
     * 用户注销
     *
     * @param request
     * @return
     */
    @PostMapping("/logout")
    public BaseResponse<Boolean> userLogout(HttpServletRequest request) {
        ThrowUtils.throwIf(request == null, ErrorCode.PARAM_ERROR);
        boolean result = userService.userLogout(request);
        return ResultUtils.success(result);
    }


}
