package com.FZGS.Relic.service.serviceimpl;

import com.FZGS.Relic.mapper.DataAnalysisMapper;
import com.FZGS.Relic.service.DataAnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DataAnalysisServiceImpl implements DataAnalysisService {

    @Autowired
    private DataAnalysisMapper dataAnalysisMapper;

    @Override
    public Map<String, Integer> getRelicsTypeDistribution() {
        List<Map<String, Object>> result = dataAnalysisMapper.countRelicsByType();
        Map<String, Integer> typeDistribution = new HashMap<>();

        for (Map<String, Object> row : result) {
            String typeName = (String) row.get("typeName");
            Long count = (Long) row.get("count");
            typeDistribution.put(typeName, count.intValue());
        }

        return typeDistribution;
    }

    @Override
    public Map<String, Integer> getRelicsYearDistribution() {
        List<Map<String, Object>> result = dataAnalysisMapper.countRelicsByYear();
        Map<String, Integer> yearDistribution = new HashMap<>();

        for (Map<String, Object> row : result) {
            String year = (String) row.get("year");
            Long count = (Long) row.get("count");
            yearDistribution.put(year, count.intValue());
        }

        return yearDistribution;
    }
}
