package com.FZGS.Relic.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface DataAnalysisMapper {

    /**
     * 按文物分类统计文物数量
     * @return 统计结果
     */
    @Select("SELECT t.typeName as typeName, COUNT(r.rid) as count " +
            "FROM relics r " +
            "LEFT JOIN type t ON r.teid = t.teid " +
            "GROUP BY t.teid, t.typeName " +
            "ORDER BY count DESC")
    List<Map<String, Object>> countRelicsByType();

    /**
     * 按文物时期统计文物数量
     * @return 统计结果
     */
    @Select("SELECT year, COUNT(rid) as count " +
            "FROM relics " +
            "WHERE year IS NOT NULL AND year != '' " +
            "GROUP BY year " +
            "ORDER BY count DESC")
    List<Map<String, Object>> countRelicsByYear();
}
