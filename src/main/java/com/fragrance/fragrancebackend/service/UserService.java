package com.fragrance.fragrancebackend.service;

import com.fragrance.fragrancebackend.model.dto.UserLoginRequest;
import com.fragrance.fragrancebackend.model.dto.UserRegisterRequest;
import com.fragrance.fragrancebackend.model.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fragrance.fragrancebackend.model.vo.UserLoginVO;
import jakarta.servlet.http.HttpServletRequest;

/**
 * @author brave
 * @description 针对表【user(用户)】的数据库操作Service
 * @createDate 2025-09-17 16:54:43
 */
public interface UserService extends IService<User> {


    /**
     * 用户注册
     *
     * @param userRegisterRequest
     * @return
     */
    Long userRegister(UserRegisterRequest userRegisterRequest);


    UserLoginVO userLogin(UserLoginRequest userLoginRequest, HttpServletRequest request);

    User getLoginUser(HttpServletRequest request);

    UserLoginVO getLoginUserVO(User user);

    boolean userLogout(HttpServletRequest request);
}
