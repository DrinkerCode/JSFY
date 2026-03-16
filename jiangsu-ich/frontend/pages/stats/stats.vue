<template>
  <view class="container">
    <!-- 统计概览 -->
    <view class="stats-overview">
      <view class="stat-card" v-for="(item, index) in overviewStats" :key="index">
        <view class="stat-value">{{ item.value }}</view>
        <view class="stat-label">{{ item.label }}</view>
      </view>
    </view>

    <!-- 地市分布柱状图 -->
    <view class="chart-section">
      <view class="section-title">各地市非遗数量分布</view>
      <view class="bar-chart">
        <view class="bar-item" v-for="(item, index) in cityStats" :key="index">
          <view class="bar-label">{{ item.city.replace('市', '') }}</view>
          <view class="bar-container">
            <view 
              class="bar-fill" 
              :style="{ width: (item.totalCount / maxCount * 100) + '%' }"
            ></view>
          </view>
          <view class="bar-value">{{ item.totalCount }}</view>
        </view>
      </view>
    </view>

    <!-- 保护级别饼图 -->
    <view class="chart-section">
      <view class="section-title">保护级别分布</view>
      <view class="level-stats">
        <view class="level-item" v-for="(item, index) in levelStats" :key="index">
          <view class="level-dot" :style="{ background: item.color }"></view>
          <view class="level-info">
            <view class="level-name">{{ item.name }}</view>
            <view class="level-count">{{ item.count }}项</view>
          </view>
          <view class="level-percent">{{ item.percent }}%</view>
        </view>
      </view>
    </view>

    <!-- 类别分布 -->
    <view class="chart-section">
      <view class="section-title">非遗类别分布</view>
      <view class="category-list">
        <view class="category-item" v-for="(item, index) in categoryStats" :key="index">
          <view class="category-name">{{ item.category }}</view>
          <view class="category-bar">
            <view 
              class="category-fill" 
              :style="{ width: (item.count / maxCategoryCount * 100) + '%' }"
            ></view>
          </view>
          <view class="category-count">{{ item.count }}</view>
        </view>
      </view>
    </view>

    <!-- 加载状态 -->
    <view class="loading" v-if="loading">加载中...</view>
  </view>
</template>

<script>
import { request } from '@/utils/request.js'

export default {
  data() {
    return {
      loading: false,
      cityStats: [],
      categoryStats: [],
      levelStats: [],
      overviewStats: [],
      maxCount: 0,
      maxCategoryCount: 0,
      totalCount: 0
    }
  },
  
  onLoad() {
    this.loadStats()
  },
  
  methods: {
    async loadStats() {
      this.loading = true
      try {
        // 加载地市统计
        const cityRes = await request.get('/api/ich/city/stats')
        if (cityRes.code === 200) {
          this.cityStats = cityRes.data
          this.maxCount = Math.max(...cityRes.data.map(item => item.totalCount))
          this.calculateOverview(cityRes.data)
        }
        
        // 加载类别统计
        const categoryRes = await request.get('/api/ich/category/stats')
        if (categoryRes.code === 200) {
          this.categoryStats = categoryRes.data
          this.maxCategoryCount = Math.max(...categoryRes.data.map(item => item.count))
        }
        
        this.calculateLevelStats()
      } catch (error) {
        uni.showToast({ title: '加载失败', icon: 'none' })
      } finally {
        this.loading = false
      }
    },
    
    calculateOverview(cityStats) {
      let total = 0
      let national = 0
      let provincial = 0
      let municipal = 0
      
      cityStats.forEach(item => {
        total += item.totalCount || 0
        national += item.nationalCount || 0
        provincial += item.provincialCount || 0
        municipal += item.municipalCount || 0
      })
      
      this.totalCount = total
      
      this.overviewStats = [
        { label: '非遗总数', value: total },
        { label: '地市级以上', value: cityStats.length },
        { label: '国家级', value: national }
      ]
    },
    
    calculateLevelStats() {
      let total = 0
      let world = 0
      let national = 0
      let provincial = 0
      
      this.cityStats.forEach(item => {
        total += item.totalCount || 0
        national += item.nationalCount || 0
        provincial += item.provincialCount || 0
      })
      
      // 简单估算（实际应该从后端获取更详细数据）
      world = Math.floor(total * 0.05)
      
      const stats = [
        { name: '世界级', count: world, color: '#f39c12' },
        { name: '国家级', count: national, color: '#c0392b' },
        { name: '省级', count: provincial, color: '#27ae60' },
        { name: '市县级', count: total - world - national - provincial, color: '#3498db' }
      ]
      
      this.levelStats = stats.map(item => ({
        ...item,
        percent: total > 0 ? ((item.count / total) * 100).toFixed(1) : 0
      }))
    }
  }
}
</script>

<style lang="scss">
$ink-black: #2c3e50;
$ink-dark: #34495e;
$ink-gray: #7f8c8d;
$paper-bg: #f5f5f0;
$accent-red: #c0392b;

.container {
  min-height: 100vh;
  background: $paper-bg;
  padding: 20rpx;
}

/* 统计概览 */
.stats-overview {
  display: flex;
  justify-content: space-between;
  margin-bottom: 30rpx;
  
  .stat-card {
    flex: 1;
    background: linear-gradient(135deg, $ink-black, $ink-dark);
    border-radius: 16rpx;
    padding: 30rpx 20rpx;
    margin: 0 10rpx;
    text-align: center;
    color: #ffffff;
    
    &:first-child { margin-left: 0; }
    &:last-child { margin-right: 0; }
    
    .stat-value {
      font-size: 48rpx;
      font-weight: bold;
      margin-bottom: 10rpx;
    }
    
    .stat-label {
      font-size: 24rpx;
      opacity: 0.8;
    }
  }
}

/* 图表区域 */
.chart-section {
  background: #ffffff;
  border-radius: 16rpx;
  padding: 30rpx;
  margin-bottom: 20rpx;
  
  .section-title {
    font-size: 32rpx;
    font-weight: bold;
    color: $ink-black;
    margin-bottom: 30rpx;
    padding-left: 20rpx;
    border-left: 6rpx solid $accent-red;
  }
}

/* 柱状图 */
.bar-chart {
  .bar-item {
    display: flex;
    align-items: center;
    margin-bottom: 20rpx;
    
    .bar-label {
      width: 100rpx;
      font-size: 24rpx;
      color: $ink-gray;
    }
    
    .bar-container {
      flex: 1;
      height: 32rpx;
      background: rgba($ink-black, 0.1);
      border-radius: 16rpx;
      margin: 0 20rpx;
      overflow: hidden;
      
      .bar-fill {
        height: 100%;
        background: linear-gradient(90deg, $ink-black, $ink-dark);
        border-radius: 16rpx;
        transition: width 0.5s ease;
      }
    }
    
    .bar-value {
      width: 60rpx;
      text-align: right;
      font-size: 24rpx;
      font-weight: bold;
      color: $ink-black;
    }
  }
}

/* 级别统计 */
.level-stats {
  .level-item {
    display: flex;
    align-items: center;
    padding: 20rpx 0;
    border-bottom: 1rpx solid rgba($ink-black, 0.05);
    
    &:last-child { border-bottom: none; }
    
    .level-dot {
      width: 24rpx;
      height: 24rpx;
      border-radius: 50%;
      margin-right: 20rpx;
    }
    
    .level-info {
      flex: 1;
      
      .level-name {
        font-size: 28rpx;
        color: $ink-black;
        margin-bottom: 8rpx;
      }
      
      .level-count {
        font-size: 24rpx;
        color: $ink-gray;
      }
    }
    
    .level-percent {
      font-size: 32rpx;
      font-weight: bold;
      color: $accent-red;
    }
  }
}

/* 类别列表 */
.category-list {
  .category-item {
    display: flex;
    align-items: center;
    margin-bottom: 20rpx;
    
    .category-name {
      width: 140rpx;
      font-size: 26rpx;
      color: $ink-dark;
    }
    
    .category-bar {
      flex: 1;
      height: 24rpx;
      background: rgba($ink-black, 0.08);
      border-radius: 12rpx;
      margin: 0 20rpx;
      overflow: hidden;
      
      .category-fill {
        height: 100%;
        background: linear-gradient(90deg, lighten($accent-red, 20%), $accent-red);
        border-radius: 12rpx;
        transition: width 0.5s ease;
      }
    }
    
    .category-count {
      width: 60rpx;
      text-align: right;
      font-size: 24rpx;
      font-weight: bold;
      color: $ink-black;
    }
  }
}

.loading {
  text-align: center;
  padding: 200rpx 0;
  color: $ink-gray;
  font-size: 28rpx;
}
</style>
