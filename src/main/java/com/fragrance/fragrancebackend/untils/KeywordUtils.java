package com.fragrance.fragrancebackend.untils;

import cn.hutool.core.util.StrUtil;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component
public class KeywordUtils {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * 解析 JSON 数组字符串并统计 TopN 高频词
     * @param keywordStrings 数据库取出的关键词字段（例如 ["['清新','优雅']","['优雅','高级']"]）
     * @param topN TopN
     * @return 高频词 TopN 列表
     */
    public static List<String> getTopNKeywords(List<String> keywordStrings, int topN) {
        Map<String, Long> freqMap = new HashMap<>();

        for (String keywordStr : keywordStrings) {
            if (StrUtil.isEmpty(keywordStr)) {
                continue;
            }

            try {
                // 去掉单引号 => 变成合法 JSON
                String fixed = keywordStr.replace("'", "\"");

                // 解析 JSON 数组
                List<String> keywords = objectMapper.readValue(fixed, new TypeReference<List<String>>() {});

                // 统计频率
                for (String k : keywords) {
                    freqMap.put(k, freqMap.getOrDefault(k, 0L) + 1);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        // 排序并取 TopN
        return freqMap.entrySet().stream()
                .sorted((a, b) -> Long.compare(b.getValue(), a.getValue()))
                .limit(topN)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
}
