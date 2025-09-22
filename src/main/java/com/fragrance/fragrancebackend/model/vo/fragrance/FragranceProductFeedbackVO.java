package com.fragrance.fragrancebackend.model.vo.fragrance;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;


@Data

public class FragranceProductFeedbackVO implements Serializable {


    /**
     * 产品ID
     */
    private String productId;

    /**
     * 产品名称
     */
    private String productName;

    /**
     * 平均评分
     */
    private BigDecimal avgRating;

    /**
     * 评论数量
     */
    private Integer reviewCount;




    private static final long serialVersionUID = 1L;
}