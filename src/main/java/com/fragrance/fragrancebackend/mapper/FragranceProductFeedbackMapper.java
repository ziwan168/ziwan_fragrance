package com.fragrance.fragrancebackend.mapper;

import com.fragrance.fragrancebackend.model.entity.FragranceProductFeedback;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fragrance.fragrancebackend.model.vo.fragrance.FragranceProductFeedbackVO;
import com.fragrance.fragrancebackend.model.vo.fragrance.ProductFeedbackVO;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;


/**
* @author brave
* &#064;description  针对表【fragrance_product_feedback(香氛产品配方与市场反馈数据)】的数据库操作Mapper
* &#064;createDate  2025-09-21 12:25:08
* &#064;Entity  com.fragrance.fragrancebackend.model.entity.FragranceProductFeedback
 */
public interface FragranceProductFeedbackMapper extends BaseMapper<FragranceProductFeedback> {

    /**
     * 获取评分趋势
     *
     * @return 评分趋势
     */
    @Select("SELECT product_id, product_name, ROUND(AVG(avg_rating),2) AS avg_rating " +
            "FROM fragrance_product_feedback GROUP BY product_id, product_name ORDER BY product_id")
    List<FragranceProductFeedbackVO> getRatingTrend();




    /**
     * 获取评论趋势
     *
     * @return 评论趋势
     */
    @Select("select product_id,product_name,sum(review_count) as review_count " +
            "from fragrance_product_feedback group by product_id, product_name ")
    List<FragranceProductFeedbackVO> getReviewTrend();

    // 产品总数（去重 product_id）
    @Select("SELECT COUNT(DISTINCT product_id) FROM fragrance_product_feedback")
    Integer countDistinctProducts();

    // 平均评分
    @Select("SELECT ROUND(AVG(avg_rating), 2) FROM fragrance_product_feedback")
    Double getAvgRating();

    // 总评论数
    @Select("SELECT SUM(review_count) FROM fragrance_product_feedback")
    Integer getTotalReviews();

    // 性别分布
    @Select("SELECT target_gender AS gender, COUNT(DISTINCT product_id) AS count " +
            "FROM fragrance_product_feedback GROUP BY target_gender")
    List<Map<String, Object>> getGenderDistribution();

    @Select("SELECT positive_keywords FROM fragrance_product_feedback WHERE positive_keywords IS NOT NULL")
    List<String> getAllPositiveKeywords();

    @Select("SELECT negative_keywords FROM fragrance_product_feedback WHERE negative_keywords IS NOT NULL")
    List<String> getAllNegativeKeywords();



    @Select("SELECT product_id AS productId, product_name AS productName, target_gender AS targetGender, " +
            "round(AVG(avg_rating),2) AS avgRating, SUM(review_count) AS totalReviewCount " +
            "FROM fragrance_product_feedback " +
            "GROUP BY product_id, product_name, target_gender")
    List<ProductFeedbackVO> getProductSummary();

    @Select("SELECT positive_keywords FROM fragrance_product_feedback WHERE product_id = #{productId}")
    List<String> getPositiveKeywordsByProductId(String productId);

    @Select("SELECT negative_keywords FROM fragrance_product_feedback WHERE product_id = #{productId}")
    List<String> getNegativeKeywordsByProductId(String productId);
}




