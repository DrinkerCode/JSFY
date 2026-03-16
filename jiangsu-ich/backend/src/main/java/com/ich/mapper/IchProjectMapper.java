package com.ich.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ich.entity.CityStatistic;
import com.ich.entity.IchProject;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
 * 非遗项目 Mapper 接口
 */
@Mapper
public interface IchProjectMapper extends BaseMapper<IchProject> {
    
    /**
     * 获取各地市统计数据
     */
    @Select("SELECT city, " +
            "COUNT(*) as totalCount, " +
            "SUM(CASE WHEN level = '国家级' THEN 1 ELSE 0 END) as nationalCount, " +
            "SUM(CASE WHEN level = '省级' THEN 1 ELSE 0 END) as provincialCount, " +
            "SUM(CASE WHEN level = '市级' THEN 1 ELSE 0 END) as municipalCount " +
            "FROM ich_project WHERE deleted = 0 GROUP BY city ORDER BY totalCount DESC")
    List<CityStatistic> getCityStatistics();
    
    /**
     * 获取类别分布统计
     */
    @Select("SELECT category, COUNT(*) as count FROM ich_project WHERE deleted = 0 GROUP BY category")
    List<Map<String, Object>> getCategoryDistribution();
    
    /**
     * 获取各地市数量统计（用于地图可视化）
     */
    @Select("SELECT city, COUNT(*) as count FROM ich_project WHERE deleted = 0 GROUP BY city")
    List<Map<String, Object>> getCityCountMap();
}
