package com.fragrance.fragrancebackend.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;

import lombok.Builder;
import lombok.Data;

/**
 * 香氛产品配方与市场反馈数据
 * &#064;TableName  fragrance_product_feedback
 */
@TableName(value ="fragrance_product_feedback")
@Data
@Builder
public class FragranceProductFeedback implements Serializable {
    /**
     * 自增主键
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 产品ID
     */
    private String productId;

    /**
     * 产品名称
     */
    private String productName;

    /**
     * 目标性别
     */
    private String targetGender;

    /**
     * 主要香调
     */
    private String mainNotes;

    /**
     * 平均评分
     */
    private BigDecimal avgRating;

    /**
     * 评论数量
     */
    private Integer reviewCount;

    /**
     * 正面关键词
     */
    private String positiveKeywords;

    /**
     * 负面关键词
     */
    private String negativeKeywords;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}