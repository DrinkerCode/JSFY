<template>
  <view class="container">
    <!-- 水墨风头部 -->
    <view class="header">
      <view class="title">江苏非遗</view>
      <view class="subtitle">传承千年文化 守护精神家园</view>
    </view>

    <!-- 搜索框 -->
    <view class="search-box">
      <input 
        class="search-input" 
        placeholder="搜索非遗项目" 
        v-model="keyword"
        @confirm="handleSearch"
      />
      <button class="search-btn" @click="handleSearch">搜索</button>
    </view>

    <!-- 地市筛选 -->
    <scroll-view class="city-scroll" scroll-x>
      <view class="city-list">
        <view 
          class="city-item" 
          :class="{ active: currentCity === item }"
          v-for="(item, index) in cities" 
          :key="index"
          @click="selectCity(item)"
        >
          {{ item }}
        </view>
      </view>
    </scroll-view>

    <!-- 非遗列表 -->
    <view class="project-list">
      <view 
        class="project-card" 
        v-for="(item, index) in projectList" 
        :key="index"
        @click="goDetail(item.id)"
      >
        <image class="project-image" :src="item.imageUrl || '/static/default.png'" mode="aspectFill" />
        <view class="project-info">
          <view class="project-name">{{ item.name }}</view>
          <view class="project-tags">
            <text class="tag tag-city">{{ item.city }}</text>
            <text class="tag tag-category">{{ item.category }}</text>
            <text class="tag tag-level" :class="item.level">{{ item.level }}</text>
          </view>
          <view class="project-desc">{{ item.description }}</view>
        </view>
      </view>
    </view>

    <!-- 空状态 -->
    <view class="empty" v-if="projectList.length === 0 && !loading">
      <text>暂无数据</text>
    </view>

    <!-- 加载状态 -->
    <view class="loading" v-if="loading">
      <text>加载中...</text>
    </view>
  </view>
</template>

<script>
import { request } from '@/utils/request.js'

export default {
  data() {
    return {
      keyword: '',
      currentCity: '全部',
      cities: ['全部'],
      projectList: [],
      loading: false,
      page: 1,
      pageSize: 10,
      total: 0
    }
  },
  
  onLoad() {
    this.loadCities()
    this.loadProjects()
  },
  
  onPullDownRefresh() {
    this.page = 1
    this.loadProjects().then(() => {
      uni.stopPullDownRefresh()
    })
  },
  
  onReachBottom() {
    if (this.total > this.projectList.length) {
      this.page++
      this.loadProjects(true)
    }
  },
  
  methods: {
    // 加载地市列表
    async loadCities() {
      try {
        const res = await request.get('/api/ich/cities')
        if (res.code === 200) {
          this.cities = ['全部', ...res.data]
        }
      } catch (error) {
        console.error('加载地市失败', error)
      }
    },
    
    // 加载项目列表
    async loadProjects(isAppend = false) {
      this.loading = true
      try {
        const params = {
          current: this.page,
          size: this.pageSize
        }
        if (this.currentCity !== '全部') {
          params.city = this.currentCity
        }
        if (this.keyword) {
          params.name = this.keyword
        }
        
        const res = await request.get('/api/ich/page', { params })
        if (res.code === 200) {
          const records = res.data.records || []
          if (isAppend) {
            this.projectList = [...this.projectList, ...records]
          } else {
            this.projectList = records
          }
          this.total = res.data.total || 0
        }
      } catch (error) {
        uni.showToast({ title: '加载失败', icon: 'none' })
      } finally {
        this.loading = false
      }
    },
    
    // 选择地市
    selectCity(city) {
      this.currentCity = city
      this.page = 1
      this.loadProjects()
    },
    
    // 搜索
    handleSearch() {
      this.page = 1
      this.loadProjects()
    },
    
    // 跳转详情
    goDetail(id) {
      uni.navigateTo({ url: `/pages/detail/detail?id=${id}` })
    }
  }
}
</script>

<style lang="scss">
/* 水墨风格配色 */
$ink-black: #2c3e50;
$ink-dark: #34495e;
$ink-gray: #7f8c8d;
$ink-light: #95a5a6;
$paper-bg: #f5f5f0;
$accent-red: #c0392b;

.container {
  min-height: 100vh;
  background: $paper-bg;
  padding-bottom: 20rpx;
}

/* 水墨风头部 */
.header {
  background: linear-gradient(135deg, $ink-black 0%, $ink-dark 100%);
  padding: 60rpx 30rpx 40rpx;
  text-align: center;
  position: relative;
  overflow: hidden;
  
  &::before {
    content: '';
    position: absolute;
    top: -50%;
    left: -50%;
    width: 200%;
    height: 200%;
    background: radial-gradient(circle, rgba(255,255,255,0.1) 0%, transparent 70%);
    animation: inkSpread 3s ease-out;
  }
  
  .title {
    font-size: 48rpx;
    font-weight: bold;
    color: #ffffff;
    margin-bottom: 16rpx;
    letter-spacing: 8rpx;
    position: relative;
    z-index: 1;
  }
  
  .subtitle {
    font-size: 24rpx;
    color: rgba(255,255,255,0.8);
    letter-spacing: 4rpx;
    position: relative;
    z-index: 1;
  }
}

@keyframes inkSpread {
  from { transform: scale(0); opacity: 0; }
  to { transform: scale(1); opacity: 1; }
}

/* 搜索框 */
.search-box {
  display: flex;
  align-items: center;
  padding: 20rpx 30rpx;
  background: #ffffff;
  margin: 20rpx;
  border-radius: 50rpx;
  box-shadow: 0 4rpx 20rpx rgba(0,0,0,0.08);
  
  .search-input {
    flex: 1;
    height: 72rpx;
    padding: 0 24rpx;
    font-size: 28rpx;
    background: $paper-bg;
    border-radius: 36rpx;
  }
  
  .search-btn {
    margin-left: 20rpx;
    padding: 0 32rpx;
    height: 72rpx;
    line-height: 72rpx;
    font-size: 28rpx;
    color: #ffffff;
    background: $ink-black;
    border-radius: 36rpx;
    border: none;
  }
}

/* 地市滚动 */
.city-scroll {
  white-space: nowrap;
  padding: 20rpx 30rpx;
  background: #ffffff;
  margin: 0 20rpx 20rpx;
  border-radius: 16rpx;
  
  .city-list {
    display: inline-flex;
    
    .city-item {
      display: inline-block;
      padding: 12rpx 28rpx;
      margin-right: 16rpx;
      font-size: 26rpx;
      color: $ink-gray;
      background: $paper-bg;
      border-radius: 30rpx;
      transition: all 0.3s;
      
      &.active {
        color: #ffffff;
        background: $ink-black;
      }
    }
  }
}

/* 项目列表 */
.project-list {
  padding: 0 20rpx;
  
  .project-card {
    display: flex;
    background: #ffffff;
    border-radius: 16rpx;
    margin-bottom: 24rpx;
    overflow: hidden;
    box-shadow: 0 4rpx 20rpx rgba(0,0,0,0.06);
    transition: all 0.3s;
    
    &:active {
      transform: scale(0.98);
    }
    
    .project-image {
      width: 240rpx;
      height: 180rpx;
      flex-shrink: 0;
      background: $paper-bg;
    }
    
    .project-info {
      flex: 1;
      padding: 20rpx;
      display: flex;
      flex-direction: column;
      justify-content: space-between;
      
      .project-name {
        font-size: 32rpx;
        font-weight: bold;
        color: $ink-black;
        margin-bottom: 12rpx;
        overflow: hidden;
        text-overflow: ellipsis;
        white-space: nowrap;
      }
      
      .project-tags {
        display: flex;
        flex-wrap: wrap;
        margin-bottom: 12rpx;
        
        .tag {
          padding: 4rpx 12rpx;
          margin-right: 12rpx;
          margin-bottom: 8rpx;
          font-size: 22rpx;
          border-radius: 8rpx;
          
          &.tag-city {
            color: $ink-black;
            background: rgba($ink-black, 0.1);
          }
          
          &.tag-category {
            color: $accent-red;
            background: rgba($accent-red, 0.1);
          }
          
          &.tag-level {
            &.世界级 {
              color: #f39c12;
              background: rgba(#f39c12, 0.1);
            }
            &.国家级 {
              color: $accent-red;
              background: rgba($accent-red, 0.1);
            }
            &.省级 {
              color: #27ae60;
              background: rgba(#27ae60, 0.1);
            }
          }
        }
      }
      
      .project-desc {
        font-size: 26rpx;
        color: $ink-gray;
        line-height: 1.6;
        overflow: hidden;
        text-overflow: ellipsis;
        display: -webkit-box;
        -webkit-line-clamp: 2;
        -webkit-box-orient: vertical;
      }
    }
  }
}

/* 空状态和加载 */
.empty, .loading {
  text-align: center;
  padding: 100rpx 0;
  color: $ink-light;
  font-size: 28rpx;
}
</style>
