package com.fragrance.fragrancebackend.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fragrance.fragrancebackend.constant.UserConstant;
import com.fragrance.fragrancebackend.exception.BusinessException;
import com.fragrance.fragrancebackend.exception.ErrorCode;
import com.fragrance.fragrancebackend.exception.ThrowUtils;
import com.fragrance.fragrancebackend.model.dto.UserLoginRequest;
import com.fragrance.fragrancebackend.model.dto.UserRegisterRequest;
import com.fragrance.fragrancebackend.model.entity.User;
import com.fragrance.fragrancebackend.mapper.UserMapper;
import com.fragrance.fragrancebackend.model.vo.UserLoginVO;
import com.fragrance.fragrancebackend.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.DigestUtils;

/**
 * @author brave
 * &#064;description  针对表【user(用户)】的数据库操作Service实现
 * &#064;createDate  2025-09-17 16:54:43
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
        implements UserService {

    @Override
    @Transactional
    public Long userRegister(UserRegisterRequest userRegisterRequest) {
        // 1. 校验
        if (StrUtil.hasBlank(userRegisterRequest.getUserAccount(),
                userRegisterRequest.getUserPassword(),
                userRegisterRequest.getCheckPassword())) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "参数为空");

        }

        String userAccount = userRegisterRequest.getUserAccount();
        String userPassword = userRegisterRequest.getUserPassword();
        String checkPassword = userRegisterRequest.getCheckPassword();

        ThrowUtils.throwIf(userAccount == null || userPassword == null || checkPassword == null, ErrorCode.PARAM_ERROR);

        ThrowUtils.throwIf(userAccount.length() < 4, ErrorCode.PARAM_ERROR, "账户过短");

        ThrowUtils.throwIf(userPassword.length() < 8 || checkPassword.length() < 8, ErrorCode.PARAM_ERROR, "用户密码过短");

        ThrowUtils.throwIf(!userPassword.equals(checkPassword), ErrorCode.PARAM_ERROR, "两次密码不一致");


        QueryWrapper<User> queryWrapper = new QueryWrapper<>();

        queryWrapper.eq("user_account", userAccount);
        long count = this.count(queryWrapper);
        ThrowUtils.throwIf(count > 0, ErrorCode.PARAM_ERROR, "账户已存在");

        //加密
        String encryptPassword = getEncryptPassword(userPassword);

        User user = User.builder().build();
        user.setUserAccount(userAccount);
        user.setUserPassword(encryptPassword);
        user.setUsername(userAccount);
        boolean save = this.save(user);
        ThrowUtils.throwIf(!save, ErrorCode.SYSTEM_ERROR, "注册失败");

        return user.getId();
    }

    @Override
    public UserLoginVO userLogin(UserLoginRequest userLoginRequest, HttpServletRequest request) {
        // 1. 校验
        if (StrUtil.hasBlank(userLoginRequest.getUserAccount(),
                userLoginRequest.getUserPassword())) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "参数为空");

        }
        String userAccount = userLoginRequest.getUserAccount();
        String userPassword = userLoginRequest.getUserPassword();
        ThrowUtils.throwIf(userAccount == null || userPassword == null, ErrorCode.PARAM_ERROR);
        ThrowUtils.throwIf(userAccount.length() < 4, ErrorCode.PARAM_ERROR, "账户错误");
        ThrowUtils.throwIf(userPassword.length() < 8, ErrorCode.PARAM_ERROR, "用户密码错误");
        String encryptPassword = getEncryptPassword(userPassword);
        //查询数据库是否存在
        LambdaQueryWrapper<User> userLambdaQueryWrapper = new LambdaQueryWrapper<>();
        userLambdaQueryWrapper.eq(User::getUserAccount, userAccount).
                eq(User::getUserPassword,encryptPassword);
         User user = this.getOne(userLambdaQueryWrapper);

        ThrowUtils.throwIf(user == null, ErrorCode.PARAM_ERROR, "用户不存在或密码错误");
        //设置登录态
        request.getSession().setAttribute(UserConstant.USER_LOGIN_STATE, user);
        //脱敏
        return this.getLoginUserVO(user);

    }

    /**
     * 获取当前登录用户
     *
     * @param request 请求
     * @return  返回用户
     */
    @Override
    public User getLoginUser(HttpServletRequest request) {
        User currentUser = (User) request.getSession().getAttribute(UserConstant.USER_LOGIN_STATE);

        ThrowUtils.throwIf(currentUser == null || currentUser.getId() == null, ErrorCode.NOT_LOGIN_ERROR);


        Long userId = currentUser.getId();
        currentUser = this.getById(userId);
        ThrowUtils.throwIf(currentUser == null, ErrorCode.NOT_LOGIN_ERROR);
        return currentUser;
    }

    /**
     * 获取当前脱敏用户
     *
     * @param user 当前用户
     * @return 返回脱敏用户
     */
    @Override
    public UserLoginVO getLoginUserVO(User user) {
        if (user == null) {
            return null;
        }
        UserLoginVO userLoginVO = UserLoginVO.builder().build();

        BeanUtil.copyProperties(user, userLoginVO);
        return userLoginVO;
    }

    /**
     * 退出登录
     *
     * @param request 请求
     * @return  返回退出结果
     */
    @Override
    public boolean userLogout(HttpServletRequest request) {
        Object userObj = request.getSession().getAttribute(UserConstant.USER_LOGIN_STATE);

        ThrowUtils.throwIf(userObj == null, ErrorCode.OPERATION_ERROR,"未登录");
        request.getSession().removeAttribute(UserConstant.USER_LOGIN_STATE);
        return true;
    }

    private String getEncryptPassword(String userPassword) {
        //加盐
        final String SALT = "fragrance";

        return DigestUtils.md5DigestAsHex((SALT + userPassword).getBytes());
    }
}




