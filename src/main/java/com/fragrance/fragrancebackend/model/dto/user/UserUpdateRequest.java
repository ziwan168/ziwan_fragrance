package com.fragrance.fragrancebackend.model.dto.user;

import com.fragrance.fragrancebackend.common.PageRequest;
import lombok.Data;

import java.io.Serializable;

/**
 * 用户注册请求体
 */
@Data
public class UserUpdateRequest extends PageRequest implements Serializable {

    private static final long serialVersionUID = -1066346249851522346L;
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
     * 用户昵称
     */
    private String username;


    /**
     * 用户简介
     */
    private String userProfile;

    /**
     * 用户角色：user/admin
     */
    private String userRole;


}
