package com.ich.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ich.entity.CityStatistic;
import com.ich.entity.IchProject;

import java.util.List;
import java.util.Map;

/**
 * 非遗项目服务接口
 */
public interface IchProjectService {
    
    /**
     * 分页查询
     */
    IPage<IchProject> pageQuery(Page<IchProject> page, IchProject project);
    
    /**
     * 根据ID查询
     */
    IchProject getById(Long id);
    
    /**
     * 保存
     */
    boolean save(IchProject project);
    
    /**
     * 更新
     */
    boolean update(IchProject project);
    
    /**
     * 删除
     */
    boolean delete(Long id);
    
    /**
     * 批量删除
     */
    boolean batchDelete(List<Long> ids);
    
    /**
     * 获取各地市统计数据
     */
    List<CityStatistic> getCityStatistics();
    
    /**
     * 获取类别分布统计
     */
    List<Map<String, Object>> getCategoryDistribution();
    
    /**
     * 获取地图数据
     */
    List<Map<String, Object>> getMapData();
    
    /**
     * 根据地市查询
     */
    List<IchProject> listByCity(String city);
    
    /**
     * 搜索
     */
    List<IchProject> search(String keyword);
}
