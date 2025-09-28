package com.FZGS.Relic.service;

import java.util.Map;

public interface DataAnalysisService {

    /**
     * 获取文物类型分布数据
     * @return Map<类型名称, 数量>
     */
    Map<String, Integer> getRelicsTypeDistribution();

    /**
     * 获取文物年代分布数据
     * @return Map<年代, 数量>
     */
    Map<String, Integer> getRelicsYearDistribution();
}
