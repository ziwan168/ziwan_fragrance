package com.fragrance.fragrancebackend.model.enums;

import cn.hutool.core.util.StrUtil;
import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

@Getter
public enum UserRoleEnum {

    USER("user", "普通用户"),
    ADMIN("admin", "管理员");

    private final String role;
    private final String value;

    private static final Map<String, UserRoleEnum> VALUE_MAP = new HashMap<>();

    static {
        for (UserRoleEnum roleEnum : UserRoleEnum.values()) {
            VALUE_MAP.put(roleEnum.getRole(), roleEnum);
        }
    }

    UserRoleEnum(String role, String value) {
        this.role = role;
        this.value = value;
    }

    public static UserRoleEnum getByRole(String role) {
        if (StrUtil.isEmpty(role)) {
            return null;
        }
        return VALUE_MAP.get(role);
    }
}
