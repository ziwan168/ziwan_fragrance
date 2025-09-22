package com.fragrance.fragrancebackend.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.fragrance.fragrancebackend.model.dto.user.UserLoginRequest;
import com.fragrance.fragrancebackend.model.dto.user.UserQueryRequest;
import com.fragrance.fragrancebackend.model.dto.user.UserRegisterRequest;
import com.fragrance.fragrancebackend.model.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fragrance.fragrancebackend.model.vo.user.UserLoginVO;
import com.fragrance.fragrancebackend.model.vo.user.UserVO;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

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


    /**
     * 用户登录
     *
     * @param userLoginRequest
     * @param request
     * @return
     */
    UserLoginVO userLogin(UserLoginRequest userLoginRequest, HttpServletRequest request);

    /**
     * 获取当前登录用户
     *
     * @param request
     * @return
     */
    User getLoginUser(HttpServletRequest request);

    /**
     * 获取当前登录用户
     *
     * @param user
     * @return
     */
    UserLoginVO getLoginUserVO(User user);

    /**
     * 用户注销
     *
     * @param request
     * @return
     */
    boolean userLogout(HttpServletRequest request);


    /**
     * 是否为管理员
     *
     * @param user
     * @return
     */
    boolean isAdmin(User user);

    /**
     * 获取脱敏的用户信息
     *
     * @param user
     * @return
     */
    UserVO getUserVO(User user);


    /**
     * 获取查询条件
     *
     * @param userQueryRequest
     * @return
     */
    QueryWrapper<User> getQueryWrapper(UserQueryRequest userQueryRequest);



    /**
     * 获取脱敏的用户列表
     *
     * @param userList 用户列表
     *
     */
    List<UserVO> getUserVOList(List<User> userList);

    String getEncryptPassword(String userPassword);
}
