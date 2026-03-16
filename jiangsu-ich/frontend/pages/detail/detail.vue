<template>
  <view class="container">
    <view class="detail-content" v-if="project">
      <!-- 头部图片 -->
      <image class="header-image" :src="project.imageUrl || '/static/default.png'" mode="aspectFill" />
      
      <!-- 基本信息 -->
      <view class="info-section">
        <view class="title">{{ project.name }}</view>
        <view class="tags">
          <text class="tag">{{ project.city }}</text>
          <text class="tag">{{ project.category }}</text>
          <text class="tag highlight">{{ project.level }}</text>
        </view>
        
        <view class="meta-info">
          <view class="meta-item" v-if="project.inheritor">
            <text class="meta-label">传承人：</text>
            <text class="meta-value">{{ project.inheritor }}</text>
          </view>
          <view class="meta-item" v-if="project.declareYear">
            <text class="meta-label">申报年份：</text>
            <text class="meta-value">{{ project.declareYear }}年</text>
          </view>
        </view>
      </view>
      
      <!-- 简介 -->
      <view class="section" v-if="project.description">
        <view class="section-title">
          <text class="section-icon">📜</text>
          <text class="section-text">项目简介</text>
        </view>
        <view class="section-content">{{ project.description }}</view>
      </view>
      
      <!-- 详细内容 -->
      <view class="section" v-if="project.content">
        <view class="section-title">
          <text class="section-icon">📖</text>
          <text class="section-text">详细介绍</text>
        </view>
        <view class="section-content detail">{{ project.content }}</view>
      </view>
      
      <!-- 地理位置 -->
      <view class="section" v-if="project.longitude && project.latitude">
        <view class="section-title">
          <text class="section-icon">📍</text>
          <text class="section-text">地理位置</text>
        </view>
        <view class="map-btn" @click="openMap">
          <text>查看地图</text>
        </view>
      </view>
    </view>
    
    <view class="loading" v-else>加载中...</view>
  </view>
</template>

<script>
import { request } from '@/utils/request.js'

export default {
  data() {
    return {
      id: null,
      project: null
    }
  },
  
  onLoad(options) {
    this.id = options.id
    this.loadDetail()
  },
  
  methods: {
    async loadDetail() {
      try {
        const res = await request.get(`/api/ich/${this.id}`)
        if (res.code === 200) {
          this.project = res.data
        }
      } catch (error) {
        uni.showToast({ title: '加载失败', icon: 'none' })
      }
    },
    
    openMap() {
      if (this.project.longitude && this.project.latitude) {
        uni.openLocation({
          longitude: parseFloat(this.project.longitude),
          latitude: parseFloat(this.project.latitude),
          name: this.project.name,
          address: `${this.project.city}`
        })
      }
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
  padding-bottom: 40rpx;
}

.detail-content {
  .header-image {
    width: 100%;
    height: 400rpx;
    background: #ddd;
  }
  
  .info-section {
    background: #ffffff;
    padding: 30rpx;
    margin-bottom: 20rpx;
    
    .title {
      font-size: 40rpx;
      font-weight: bold;
      color: $ink-black;
      margin-bottom: 20rpx;
    }
    
    .tags {
      display: flex;
      flex-wrap: wrap;
      margin-bottom: 20rpx;
      
      .tag {
        padding: 8rpx 20rpx;
        margin-right: 16rpx;
        margin-bottom: 12rpx;
        font-size: 24rpx;
        border-radius: 30rpx;
        background: rgba($ink-black, 0.08);
        color: $ink-black;
        
        &.highlight {
          background: rgba($accent-red, 0.15);
          color: $accent-red;
        }
      }
    }
    
    .meta-info {
      .meta-item {
        display: flex;
        margin-bottom: 12rpx;
        font-size: 28rpx;
        
        .meta-label {
          color: $ink-gray;
        }
        
        .meta-value {
          color: $ink-black;
          font-weight: 500;
        }
      }
    }
  }
  
  .section {
    background: #ffffff;
    padding: 30rpx;
    margin-bottom: 20rpx;
    
    .section-title {
      display: flex;
      align-items: center;
      margin-bottom: 20rpx;
      padding-bottom: 16rpx;
      border-bottom: 2rpx solid rgba($ink-black, 0.1);
      
      .section-icon {
        font-size: 32rpx;
        margin-right: 12rpx;
      }
      
      .section-text {
        font-size: 32rpx;
        font-weight: bold;
        color: $ink-black;
      }
    }
    
    .section-content {
      font-size: 28rpx;
      line-height: 1.8;
      color: $ink-dark;
      text-align: justify;
      
      &.detail {
        white-space: pre-wrap;
      }
    }
    
    .map-btn {
      padding: 20rpx;
      text-align: center;
      background: linear-gradient(135deg, $ink-black, $ink-dark);
      color: #ffffff;
      border-radius: 12rpx;
      font-size: 28rpx;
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
