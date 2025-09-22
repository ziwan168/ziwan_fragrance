package com.fragrance.fragrancebackend.model.vo.fragrance;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class ProductFeedbackVO {
    private String productId;
    private String productName;
    private String targetGender;
    private BigDecimal avgRating;        // 平均评分
    private Integer totalReviewCount;    // 总评论数
    private List<String> topPositiveKeywords; // 正面关键词 TopN
    private List<String> topNegativeKeywords; // 负面关键词 TopN
}
