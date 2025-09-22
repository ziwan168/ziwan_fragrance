package com.fragrance.fragrancebackend.model.dto.user;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;


/**
 * 用户登录返回信息
 */
@Data
@Builder
public class UserAddRequset implements Serializable {
    private static final long serialVersionUID = 6766203617953705508L;
    /**
     * 账号
     */
    private String userAccount;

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


}