package com.fragrance.fragrancebackend.model.vo.user;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;


/**
 * 用户登录返回信息
 */
@Data
@Builder
public class UserLoginVO implements Serializable {
    private static final long serialVersionUID = 6766203617953705508L;
    /**
     * id
     */
    private Long id;

    /**
     * 账号
     */
    private String userAccount;

    /**
     * 手机号
     */
    private String userPhone;

    /**
     * 密码
     */
    private String userPassword;

    /**
     * 用户昵称
     */
    private String username;

    /**
     * 用户头像
     */
    private String userAvatar;

    /**
     * 用户简介
     */
    private String userProfile;

    /**
     * 用户角色：user/admin
     */
    private String userRole;

    /**
     * 编辑时间
     */
    private Date editTime;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;



}