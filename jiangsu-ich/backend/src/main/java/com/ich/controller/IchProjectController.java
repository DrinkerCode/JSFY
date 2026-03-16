package com.ich.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ich.entity.CityStatistic;
import com.ich.entity.IchProject;
import com.ich.service.IchProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 非遗项目控制器
 */
@RestController
@RequestMapping("/api/ich")
@CrossOrigin(origins = "*")
public class IchProjectController {
    
    @Autowired
    private IchProjectService ichProjectService;
    
    /**
     * 分页查询
     */
    @GetMapping("/page")
    public Result<IPage<IchProject>> page(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size,
            IchProject project) {
        Page<IchProject> page = new Page<>(current, size);
        IPage<IchProject> result = ichProjectService.pageQuery(page, project);
        return Result.success(result);
    }
    
    /**
     * 根据ID查询
     */
    @GetMapping("/{id}")
    public Result<IchProject> getById(@PathVariable Long id) {
        IchProject project = ichProjectService.getById(id);
        if (project == null) {
            return Result.error("未找到该非遗项目");
        }
        return Result.success(project);
    }
    
    /**
     * 保存
     */
    @PostMapping
    public Result<Boolean> save(@RequestBody IchProject project) {
        boolean success = ichProjectService.save(project);
        return success ? Result.success(true) : Result.error("保存失败");
    }
    
    /**
     * 更新
     */
    @PutMapping
    public Result<Boolean> update(@RequestBody IchProject project) {
        boolean success = ichProjectService.update(project);
        return success ? Result.success(true) : Result.error("更新失败");
    }
    
    /**
     * 删除
     */
    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        boolean success = ichProjectService.delete(id);
        return success ? Result.success(true) : Result.error("删除失败");
    }
    
    /**
     * 批量删除
     */
    @DeleteMapping("/batch")
    public Result<Boolean> batchDelete(@RequestBody List<Long> ids) {
        boolean success = ichProjectService.batchDelete(ids);
        return success ? Result.success(true) : Result.error("批量删除失败");
    }
    
    /**
     * 获取各地市统计数据
     */
    @GetMapping("/city/stats")
    public Result<List<CityStatistic>> getCityStatistics() {
        List<CityStatistic> stats = ichProjectService.getCityStatistics();
        return Result.success(stats);
    }
    
    /**
     * 获取类别分布统计
     */
    @GetMapping("/category/stats")
    public Result<List<Map<String, Object>>> getCategoryDistribution() {
        List<Map<String, Object>> stats = ichProjectService.getCategoryDistribution();
        return Result.success(stats);
    }
    
    /**
     * 获取地图数据
     */
    @GetMapping("/map/data")
    public Result<List<Map<String, Object>>> getMapData() {
        List<Map<String, Object>> data = ichProjectService.getMapData();
        return Result.success(data);
    }
    
    /**
     * 根据地市查询
     */
    @GetMapping("/city/{city}")
    public Result<List<IchProject>> listByCity(@PathVariable String city) {
        List<IchProject> list = ichProjectService.listByCity(city);
        return Result.success(list);
    }
    
    /**
     * 搜索
     */
    @GetMapping("/search")
    public Result<List<IchProject>> search(@RequestParam String keyword) {
        List<IchProject> list = ichProjectService.search(keyword);
        return Result.success(list);
    }
    
    /**
     * 获取所有地市列表
     */
    @GetMapping("/cities")
    public Result<List<String>> getCities() {
        List<String> cities = List.of(
            "南京市", "无锡市", "徐州市", "常州市", "苏州市", 
            "南通市", "连云港市", "淮安市", "盐城市", "扬州市", 
            "镇江市", "泰州市", "宿迁市"
        );
        return Result.success(cities);
    }
}
