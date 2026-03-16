package com.ich.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ich.entity.CityStatistic;
import com.ich.entity.IchProject;
import com.ich.mapper.IchProjectMapper;
import com.ich.service.IchProjectService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Map;

/**
 * 非遗项目服务实现类
 */
@Service
public class IchProjectServiceImpl extends ServiceImpl<IchProjectMapper, IchProject> implements IchProjectService {
    
    @Override
    public IPage<IchProject> pageQuery(Page<IchProject> page, IchProject project) {
        LambdaQueryWrapper<IchProject> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(project.getCity())) {
            wrapper.eq(IchProject::getCity, project.getCity());
        }
        if (StringUtils.hasText(project.getCategory())) {
            wrapper.eq(IchProject::getCategory, project.getCategory());
        }
        if (StringUtils.hasText(project.getLevel())) {
            wrapper.eq(IchProject::getLevel, project.getLevel());
        }
        if (StringUtils.hasText(project.getName())) {
            wrapper.like(IchProject::getName, project.getName());
        }
        
        wrapper.orderByDesc(IchProject::getSortOrder)
               .orderByDesc(IchProject::getCreateTime);
        
        return this.page(page, wrapper);
    }
    
    @Override
    public IchProject getById(Long id) {
        return this.getById(id);
    }
    
    @Override
    public boolean save(IchProject project) {
        return this.save(project);
    }
    
    @Override
    public boolean update(IchProject project) {
        return this.updateById(project);
    }
    
    @Override
    public boolean delete(Long id) {
        return this.removeById(id);
    }
    
    @Override
    public boolean batchDelete(List<Long> ids) {
        return this.removeByIds(ids);
    }
    
    @Override
    public List<CityStatistic> getCityStatistics() {
        return baseMapper.getCityStatistics();
    }
    
    @Override
    public List<Map<String, Object>> getCategoryDistribution() {
        return baseMapper.getCategoryDistribution();
    }
    
    @Override
    public List<Map<String, Object>> getMapData() {
        return baseMapper.getCityCountMap();
    }
    
    @Override
    public List<IchProject> listByCity(String city) {
        LambdaQueryWrapper<IchProject> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(IchProject::getCity, city)
               .orderByDesc(IchProject::getSortOrder);
        return this.list(wrapper);
    }
    
    @Override
    public List<IchProject> search(String keyword) {
        LambdaQueryWrapper<IchProject> wrapper = new LambdaQueryWrapper<>();
        wrapper.and(w -> w.like(IchProject::getName, keyword)
                         .or()
                         .like(IchProject::getDescription, keyword)
                         .or()
                         .like(IchProject::getContent, keyword));
        return this.list(wrapper);
    }
}
