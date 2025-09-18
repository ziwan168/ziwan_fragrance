use fragrance;
CREATE TABLE IF NOT EXISTS user
(
    id             BIGINT AUTO_INCREMENT COMMENT 'id' PRIMARY KEY,
    user_account   VARCHAR(256)  NOT NULL COMMENT '账号',
    user_phone     VARCHAR(128)  NULL COMMENT '手机号',
    user_password  VARCHAR(512)  NOT NULL COMMENT '密码',
    username       VARCHAR(256)  NULL COMMENT '用户昵称',
    user_avatar    VARCHAR(1024) NULL COMMENT '用户头像',
    user_profile   VARCHAR(512)  NULL COMMENT '用户简介',
    user_role      VARCHAR(256)  NOT NULL DEFAULT 'user' COMMENT '用户角色：user/admin',
    edit_time      DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '编辑时间',
    create_time    DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time    DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP
    ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    is_delete      TINYINT       NOT NULL DEFAULT 0 COMMENT '是否删除',
    UNIQUE KEY uk_user_account (user_account),
    INDEX idx_username (username)
    ) COMMENT='用户'
    COLLATE=utf8mb4_unicode_ci;