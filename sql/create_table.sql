use fragrance;
CREATE TABLE IF NOT EXISTS user
(
    id            BIGINT AUTO_INCREMENT COMMENT 'id' PRIMARY KEY,
    user_account  VARCHAR(256)  NOT NULL COMMENT '账号',
    user_phone    VARCHAR(128)  NULL COMMENT '手机号',
    user_password VARCHAR(512)  NOT NULL COMMENT '密码',
    username      VARCHAR(256)  NULL COMMENT '用户昵称',
    user_avatar   VARCHAR(1024) NULL COMMENT '用户头像',
    user_profile  VARCHAR(512)  NULL COMMENT '用户简介',
    user_role     VARCHAR(256)  NOT NULL DEFAULT 'user' COMMENT '用户角色：user/admin',
    edit_time     DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '编辑时间',
    create_time   DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time   DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    is_delete     TINYINT       NOT NULL DEFAULT 0 COMMENT '是否删除',
    UNIQUE KEY uk_user_account (user_account),
    INDEX idx_username (username)
) COMMENT ='用户'
    COLLATE = utf8mb4_unicode_ci;


CREATE TABLE sales_channel_performance
(
    id                        INT PRIMARY KEY AUTO_INCREMENT COMMENT '自增主键',
    channel                   VARCHAR(50)    NOT NULL COMMENT '渠道',
    product_id                VARCHAR(20)    NOT NULL COMMENT '产品ID',
    period_dt                 DATETIME       NOT NULL COMMENT '时期',
    gmv                       DECIMAL(12, 2) NOT NULL COMMENT '总交易额(GMV)',
    conversion_rate           DECIMAL(5, 2) COMMENT '转化率(%)',
    avg_order_value           DECIMAL(10, 2) COMMENT '平均订单价值',
    customer_acquisition_cost DECIMAL(10, 2) COMMENT '客户获取成本',
    best_selling_product      VARCHAR(100) COMMENT '最畅销产品'
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='各销售渠道销售业绩数据';


CREATE TABLE customer_purchase_satisfaction
(
    id                      INT PRIMARY KEY AUTO_INCREMENT COMMENT '自增主键',
    customer_id             VARCHAR(20) NOT NULL COMMENT '客户ID',
    age_group               VARCHAR(20) COMMENT '年龄段',
    city_tier               VARCHAR(20) COMMENT '城市等级',
    first_purchase_date     DATETIME COMMENT '首次购买日期',
    customer_lifetime_value DECIMAL(10, 2) COMMENT '客户终身价值',
    recent_purchase_product VARCHAR(20) COMMENT '最近购买产品',
    avg_order_value         DECIMAL(10, 2) COMMENT '平均订单价值',
    purchase_frequency_days INT COMMENT '购买频率(天)',
    satisfaction_score      INT COMMENT '满意度评分'
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='客户购买记录与满意度评分';

CREATE TABLE customer_churn_warning
(
    id                    INT PRIMARY KEY AUTO_INCREMENT COMMENT '自增主键',
    customer_id           VARCHAR(20) NOT NULL COMMENT '客户ID',
    churn_probability     DECIMAL(5, 3) COMMENT '流失概率',
    churn_risk            VARCHAR(10) COMMENT '流失风险',
    key_factors           JSON COMMENT '关键因素',
    last_interaction_date DATETIME COMMENT '最后互动日期',
    recommended_actions   JSON COMMENT '建议措施'
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='客户流失预警模型数据';


CREATE TABLE regional_market_sales
(
    id                 INT PRIMARY KEY AUTO_INCREMENT COMMENT '自增主键',
    region             VARCHAR(20) COMMENT '区域',
    product_id         VARCHAR(20) COMMENT '产品ID',
    period_dt          DATETIME COMMENT '时期',
    sales_volume       INT COMMENT '销售量',
    market_share       DECIMAL(5, 2) COMMENT '市场份额(%)',
    growth_rate        DECIMAL(5, 2) COMMENT '增长率(%)',
    key_customer_count INT COMMENT '关键客户数量'
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='区域市场销售分布数据';



CREATE TABLE social_media_sentiment
(
    id                   INT PRIMARY KEY AUTO_INCREMENT COMMENT '自增主键',
    product_id           VARCHAR(20) COMMENT '产品ID',
    date_dt              DATETIME COMMENT '日期',
    platform             VARCHAR(20) COMMENT '平台',
    mention_count        INT COMMENT '提及次数',
    sentiment_score      DECIMAL(4, 2) COMMENT '情感得分',
    top_positive_comment VARCHAR(255) COMMENT '热门正面评论',
    top_negative_comment VARCHAR(255) COMMENT '热门负面评论'
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='社交媒体提及与情感分析数据';

CREATE TABLE iot_device_sensor
(
    id           INT PRIMARY KEY AUTO_INCREMENT COMMENT '自增主键',
    device_id    VARCHAR(30) COMMENT '设备ID',
    parameter    VARCHAR(30) COMMENT '参数',
    value        DECIMAL(8, 2) COMMENT '数值',
    unit         VARCHAR(20) COMMENT '单位',
    ts           DATETIME COMMENT '时间戳',
    normal_range VARCHAR(50) COMMENT '正常范围',
    status       VARCHAR(20) COMMENT '状态'
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='生产车间IoT设备传感器数据';


CREATE TABLE production_plan_execution
(
    id              INT PRIMARY KEY AUTO_INCREMENT COMMENT '自增主键',
    line_name       VARCHAR(30) COMMENT '生产线',
    product_id      VARCHAR(20) COMMENT '产品ID',
    date_dt         DATETIME COMMENT '日期',
    planned_output  INT COMMENT '计划产量',
    actual_output   INT COMMENT '实际产量',
    downtime_min    INT COMMENT '停机时间(分钟)',
    downtime_reason VARCHAR(100) COMMENT '停机原因',
    oee             DECIMAL(5, 2) COMMENT '设备综合效率(OEE)%'
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='生产计划与实际执行数据';


CREATE TABLE quality_anomaly_prediction
(
    id              INT PRIMARY KEY AUTO_INCREMENT COMMENT '自增主键',
    product_id      VARCHAR(20) COMMENT '产品ID',
    production_date DATETIME COMMENT '生产日期',
    anomaly_prob    DECIMAL(5, 3) COMMENT '异常概率',
    predicted_issue VARCHAR(100) COMMENT '预测问题',
    suggestion      VARCHAR(100) COMMENT '建议措施',
    confidence      DECIMAL(4, 2) COMMENT '置信度'
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='生产质量异常预测模型数据';

CREATE TABLE market_demand_forecast
(
    id                  INT PRIMARY KEY AUTO_INCREMENT COMMENT '自增主键',
    product_id          VARCHAR(20) COMMENT '产品ID',
    period_dt           DATETIME COMMENT '时期',
    base_demand         INT COMMENT '基础需求',
    seasonal_factor     DECIMAL(5, 2) COMMENT '季节性因子',
    trend_factor        DECIMAL(5, 2) COMMENT '趋势因子',
    forecast_demand     INT COMMENT '预测需求',
    confidence_interval VARCHAR(20) COMMENT '置信区间'
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='市场需求预测模型数据';


CREATE TABLE fragrance_product_feedback
(
    id                INT PRIMARY KEY AUTO_INCREMENT COMMENT '自增主键',
    product_id        VARCHAR(20) COMMENT '产品ID',
    product_name      VARCHAR(50) COMMENT '产品名称',
    target_gender     VARCHAR(10) COMMENT '目标性别',
    main_notes        TEXT COMMENT '主要香调',
    avg_rating        DECIMAL(3, 1) COMMENT '平均评分',
    review_count      INT COMMENT '评论数量',
    positive_keywords TEXT COMMENT '正面关键词',
    negative_keywords TEXT COMMENT '负面关键词'
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='香氛产品配方与市场反馈数据';



CREATE TABLE market_trend_consumer
(
    id                        INT PRIMARY KEY AUTO_INCREMENT COMMENT '自增主键',
    region                    VARCHAR(20) COMMENT '区域',
    note_family               VARCHAR(20) COMMENT '香调家族',
    market_size               INT COMMENT '市场规模',
    growth_rate               DECIMAL(5, 2) COMMENT '增长率(%)',
    consumer_preference_score DECIMAL(5, 2) COMMENT '消费者偏好得分',
    key_group                 VARCHAR(50) COMMENT '关键人群',
    trend_indicator           VARCHAR(20) COMMENT '趋势指标'
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='香氛市场趋势与消费者行为数据';


CREATE TABLE consumer_preference_survey
(
    id                    INT PRIMARY KEY AUTO_INCREMENT COMMENT '自增主键',
    demographic           VARCHAR(50) COMMENT '人口统计',
    sample_size           INT COMMENT '样本量',
    preferred_note_family TEXT COMMENT '偏好香调家族',
    important_factors     TEXT COMMENT '重要因素',
    preferred_price_range VARCHAR(50) COMMENT '偏好价格区间'
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='消费者偏好调研数据';


CREATE TABLE new_product_market_acceptance
(
    id                      INT PRIMARY KEY AUTO_INCREMENT COMMENT '自增主键',
    product_id              VARCHAR(20) COMMENT '产品ID',
    product_name            VARCHAR(50) COMMENT '产品名称',
    target_gender           VARCHAR(10) COMMENT '目标性别',
    predicted_score         DECIMAL(3, 1) COMMENT '预测评分',
    predicted_sales         INT COMMENT '预测销量',
    market_acceptance_score DECIMAL(5, 2) COMMENT '市场接受度得分',
    key_success_factors     TEXT COMMENT '关键成功因素',
    potential_risks         TEXT COMMENT '潜在风险'
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='新产品市场接受度预测模型数据';


CREATE TABLE marketing_campaign_effect
(
    id              INT PRIMARY KEY AUTO_INCREMENT COMMENT '自增主键',
    campaign_id     VARCHAR(20) COMMENT '活动ID',
    campaign_name   VARCHAR(50) COMMENT '活动名称',
    channel         VARCHAR(50) COMMENT '渠道',
    start_date      DATETIME COMMENT '开始日期',
    end_date        DATETIME COMMENT '结束日期',
    total_budget    DECIMAL(12, 2) COMMENT '总预算',
    spent           DECIMAL(12, 2) COMMENT '已花费',
    impressions     INT COMMENT '展示次数',
    interactions    INT COMMENT '互动次数',
    conversions     INT COMMENT '转化次数',
    conversion_rate DECIMAL(5, 2) COMMENT '转化率(%)',
    roi             DECIMAL(5, 2) COMMENT '投资回报率(ROI)'
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='营销活动投入与效果数据';

CREATE TABLE raw_material_inventory
(
    id                 INT PRIMARY KEY AUTO_INCREMENT COMMENT '自增主键',
    material_id        VARCHAR(20) NOT NULL COMMENT '原料ID',
    material_name      VARCHAR(50) COMMENT '原料名称',
    supplier           VARCHAR(50) COMMENT '供应商',
    current_stock      DECIMAL(10, 2) COMMENT '当前库存(kg)',
    reorder_level      DECIMAL(10, 2) COMMENT '再订购水平(kg)',
    unit_cost          DECIMAL(12, 2) COMMENT '单位成本',
    last_purchase_date DATETIME COMMENT '最后采购日期',
    lead_time_days     INT COMMENT '交货周期(天)'
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='原料采购与库存水平数据';



CREATE TABLE raw_material_cost_availability
(
    id              INT PRIMARY KEY AUTO_INCREMENT COMMENT '自增主键',
    material_id     VARCHAR(20) NOT NULL COMMENT '原料ID',
    material_name   VARCHAR(50) COMMENT '原料名称',
    supplier        VARCHAR(50) COMMENT '供应商',
    current_price   DECIMAL(12, 2) COMMENT '当前价格',
    availability    VARCHAR(20) COMMENT '可用性',
    price_trend     VARCHAR(20) COMMENT '价格趋势',
    lead_time_days  INT COMMENT '交货周期(天)',
    seasonal_impact VARCHAR(20) COMMENT '季节性影响'
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='原料成本与可用性数据';