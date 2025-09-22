package com.fragrance.fragrancebackend.service.impl;

import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fragrance.fragrancebackend.model.entity.FragranceProductFeedback;
import com.fragrance.fragrancebackend.model.vo.fragrance.FragranceProductFeedbackVO;
import com.fragrance.fragrancebackend.model.vo.fragrance.ProductFeedbackVO;
import com.fragrance.fragrancebackend.service.FragranceProductFeedbackService;
import com.fragrance.fragrancebackend.mapper.FragranceProductFeedbackMapper;
import com.fragrance.fragrancebackend.untils.KeywordUtils;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @author brave
 * &#064;description  针对表【fragrance_product_feedback(香氛产品配方与市场反馈数据)】的数据库操作Service实现
 * &#064;createDate  2025-09-21 12:25:08
 */
@Service
public class FragranceProductFeedbackServiceImpl extends ServiceImpl<FragranceProductFeedbackMapper, FragranceProductFeedback>
        implements FragranceProductFeedbackService {

    @Resource
    private FragranceProductFeedbackMapper fragranceProductFeedbackMapper;

    @Override
    public List<FragranceProductFeedbackVO> getRatingTrend() {
        return fragranceProductFeedbackMapper.getRatingTrend();
    }

    @Override
    public List<FragranceProductFeedbackVO> getReviewTrend() {
        return fragranceProductFeedbackMapper.getReviewTrend();

    }

    @Override
    public Map<String, Object> getDashboardOverview() {
        Map<String, Object> result = new HashMap<>();
        // 1. 不同产品数量
        Integer totalProducts = fragranceProductFeedbackMapper.countDistinctProducts();
        result.put("totalProducts", totalProducts);

        // 2. 平均评分
        Double avgRating = fragranceProductFeedbackMapper.getAvgRating();
        result.put("avgRating", avgRating);

        // 3. 总评论数
        Integer totalReviews = fragranceProductFeedbackMapper.getTotalReviews();
        result.put("totalReviews", totalReviews);


        // 4. 性别分布
        List<Map<String, Object>> genderDist = fragranceProductFeedbackMapper.getGenderDistribution();
        result.put("genderDistribution", genderDist);


        // 正面关键词 TopN
        List<String> positiveKeywordStrings = fragranceProductFeedbackMapper.getAllPositiveKeywords();
        List<String> topPositiveKeywords = KeywordUtils.getTopNKeywords(positiveKeywordStrings, 5);
        result.put("topPositiveKeywords", topPositiveKeywords);

        // 负面关键词 TopN
        List<String> negativeKeywordStrings = fragranceProductFeedbackMapper.getAllNegativeKeywords();
        List<String> topNegativeKeywords = KeywordUtils.getTopNKeywords(negativeKeywordStrings, 5);
        result.put("topNegativeKeywords", topNegativeKeywords);

        return result;
    }


    @Override
    public List<ProductFeedbackVO> getProductFeedbackSummary() {
        List<ProductFeedbackVO> summaryList = fragranceProductFeedbackMapper.getProductSummary();

        for (ProductFeedbackVO vo : summaryList) {
            // 正面关键词 Top 5
            List<String> positiveJsonList = fragranceProductFeedbackMapper.getPositiveKeywordsByProductId(vo.getProductId());
            List<String> allPositiveKeywords = new ArrayList<>();
            for (String jsonStr : positiveJsonList) {
                allPositiveKeywords.addAll(JSONUtil.toList(jsonStr, String.class));
            }
            Map<String, Long> posCount = allPositiveKeywords.stream()
                    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
            List<String> topPositive = posCount.entrySet().stream()
                    .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                    .limit(5)
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toList());
            vo.setTopPositiveKeywords(topPositive);

            // 负面关键词 Top 5
            List<String> negativeJsonList = fragranceProductFeedbackMapper.getNegativeKeywordsByProductId(vo.getProductId());
            List<String> allNegativeKeywords = new ArrayList<>();
            for (String jsonStr : negativeJsonList) {
                allNegativeKeywords.addAll(JSONUtil.toList(jsonStr, String.class));
            }
            Map<String, Long> negCount = allNegativeKeywords.stream()
                    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
            List<String> topNegative = negCount.entrySet().stream()
                    .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                    .limit(5)
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toList());
            vo.setTopNegativeKeywords(topNegative);
        }

        return summaryList;
    }

}




