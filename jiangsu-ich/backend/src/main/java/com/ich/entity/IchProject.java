package com.ich.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 非遗项目实体类
 */
@Data
@TableName("ich_project")
public class IchProject {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 项目名称
     */
    private String name;
    
    /**
     * 所属地市（南京、苏州、无锡等13市）
     */
    private String city;
    
    /**
     * 非遗类别（传统技艺、传统美术、传统戏剧等）
     */
    private String category;
    
    /**
     * 保护级别（国家级、省级、市级、县级）
     */
    private String level;
    
    /**
     * 简介
     */
    private String description;
    
    /**
     * 详细内容
     */
    private String content;
    
    /**
     * 图片URL
     */
    private String imageUrl;
    
    /**
     * 传承人
     */
    private String inheritor;
    
    /**
     * 申报年份
     */
    private Integer declareYear;
    
    /**
     * 经度
     */
    private Double longitude;
    
    /**
     * 纬度
     */
    private Double latitude;
    
    /**
     * 排序值
     */
    private Integer sortOrder;
    
    /**
     * 是否删除 0-未删除 1-已删除
     */
    @TableLogic
    private Integer deleted;
    
    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
