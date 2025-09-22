package com.fragrance.fragrancebackend.service;

import com.fragrance.fragrancebackend.model.entity.FragranceProductFeedback;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fragrance.fragrancebackend.model.vo.fragrance.FragranceProductFeedbackVO;
import com.fragrance.fragrancebackend.model.vo.fragrance.ProductFeedbackVO;

import java.util.List;
import java.util.Map;

/**
* @author brave
* &#064;description  针对表【fragrance_product_feedback(香氛产品配方与市场反馈数据)】的数据库操作Service
* &#064;createDate  2025-09-21 12:25:08
 */
public interface FragranceProductFeedbackService extends IService<FragranceProductFeedback> {


    /**
     * 获取评分趋势
     * @return
     */
    List<FragranceProductFeedbackVO> getRatingTrend();


    /**
     * 获取评论趋势
     * @return
     */
    List<FragranceProductFeedbackVO> getReviewTrend();

    /**
     * 获取仪表盘概览
     * @return
     */
    Map<String, Object> getDashboardOverview();



    List<ProductFeedbackVO> getProductFeedbackSummary();
}
