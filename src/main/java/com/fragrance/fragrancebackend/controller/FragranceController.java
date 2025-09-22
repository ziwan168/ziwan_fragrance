package com.fragrance.fragrancebackend.controller;

import com.fragrance.fragrancebackend.common.BaseResponse;
import com.fragrance.fragrancebackend.common.ResultUtils;
import com.fragrance.fragrancebackend.model.vo.fragrance.FragranceProductFeedbackVO;
import com.fragrance.fragrancebackend.model.vo.fragrance.ProductFeedbackVO;
import com.fragrance.fragrancebackend.service.FragranceProductFeedbackService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/Fragrance")
public class FragranceController {

    @Resource
    private FragranceProductFeedbackService fragranceService;
    /**
     * 评分趋势折线图
     */
    @GetMapping("/trend/ratings")
    public BaseResponse<List<FragranceProductFeedbackVO>> getRatingTrend() {
        List<FragranceProductFeedbackVO> result = fragranceService.getRatingTrend();
        return ResultUtils.success(result);
    }

    /**
     * 评论趋势折线图
     */
    @GetMapping("/trend/review")
    public BaseResponse<List<FragranceProductFeedbackVO>> getReviewTrend() {
        List<FragranceProductFeedbackVO> result = fragranceService.getReviewTrend();
        return ResultUtils.success(result);
    }

    /**
     * 仪表盘数据
     */
    @GetMapping("/dashboard")
    public BaseResponse<Map<String, Object>> getDashboardOverview() {
        Map<String, Object> result = fragranceService.getDashboardOverview();
        return ResultUtils.success(result);
    }


    /**
     * 反馈分析
     */
    @GetMapping("/summary")
    public BaseResponse<List<ProductFeedbackVO>> getProductSummary() {
        List<ProductFeedbackVO> list = fragranceService.getProductFeedbackSummary();
        return ResultUtils.success(list);
    }

}
