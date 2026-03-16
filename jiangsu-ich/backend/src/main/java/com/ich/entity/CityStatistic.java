package com.ich.entity;

import lombok.Data;

/**
 * 地市统计数据 DTO
 */
@Data
public class CityStatistic {
    
    private String city;
    
    /**
     * 非遗项目总数
     */
    private Long totalCount;
    
    /**
     * 国家级数量
     */
    private Long nationalCount;
    
    /**
     * 省级数量
     */
    private Long provincialCount;
    
    /**
     * 市级数量
     */
    private Long municipalCount;
    
    /**
     * 类别分布 JSON
     */
    private String categoryDistribution;
}
