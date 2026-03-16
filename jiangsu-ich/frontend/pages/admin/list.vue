<template>
  <view class="container">
    <!-- 搜索和筛选 -->
    <view class="toolbar">
      <input 
        class="search-input" 
        placeholder="搜索项目名称" 
        v-model="keyword"
        @confirm="handleSearch"
      />
      <button class="add-btn" @click="goEdit()">+ 新增</button>
    </view>

    <!-- 数据列表 -->
    <view class="data-list">
      <view class="data-item" v-for="(item, index) in dataList" :key="index">
        <view class="item-info">
          <view class="item-name">{{ item.name }}</view>
          <view class="item-meta">
            <text>{{ item.city }}</text>
            <text>{{ item.category }}</text>
            <text>{{ item.level }}</text>
          </view>
        </view>
        <view class="item-actions">
          <button class="action-btn edit" @click="goEdit(item.id)">编辑</button>
          <button class="action-btn delete" @click="handleDelete(item.id)">删除</button>
        </view>
      </view>
    </view>

    <!-- 空状态 -->
    <view class="empty" v-if="dataList.length === 0 && !loading">
      <text>暂无数据</text>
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
      keyword: '',
      dataList: [],
      loading: false,
      page: 1,
      pageSize: 20,
      total: 0
    }
  },
  
  onLoad() {
    this.loadData()
  },
  
  onPullDownRefresh() {
    this.page = 1
    this.loadData().then(() => {
      uni.stopPullDownRefresh()
    })
  },
  
  methods: {
    async loadData(isAppend = false) {
      this.loading = true
      try {
        const res = await request.get('/api/ich/page', {
          params: {
            current: this.page,
            size: this.pageSize,
            name: this.keyword
          }
        })
        
        if (res.code === 200) {
          const records = res.data.records || []
          if (isAppend) {
            this.dataList = [...this.dataList, ...records]
          } else {
            this.dataList = records
          }
          this.total = res.data.total || 0
        }
      } catch (error) {
        uni.showToast({ title: '加载失败', icon: 'none' })
      } finally {
        this.loading = false
      }
    },
    
    handleSearch() {
      this.page = 1
      this.loadData()
    },
    
    goEdit(id) {
      uni.navigateTo({ 
        url: `/pages/admin/edit?id=${id || ''}` 
      })
    },
    
    async handleDelete(id) {
      try {
        await uni.showModal({
          title: '确认删除',
          content: '确定要删除该项目吗？'
        })
        
        const res = await request.delete(`/api/ich/${id}`)
        if (res.code === 200) {
          uni.showToast({ title: '删除成功', icon: 'success' })
          this.loadData()
        } else {
          uni.showToast({ title: res.message || '删除失败', icon: 'none' })
        }
      } catch (error) {
        if (error.errMsg !== 'cancel') {
          uni.showToast({ title: '操作失败', icon: 'none' })
        }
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
$success-green: #27ae60;

.container {
  min-height: 100vh;
  background: $paper-bg;
  padding-bottom: 20rpx;
}

.toolbar {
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
  
  .add-btn {
    margin-left: 20rpx;
    padding: 0 32rpx;
    height: 72rpx;
    line-height: 72rpx;
    font-size: 28rpx;
    color: #ffffff;
    background: $accent-red;
    border-radius: 36rpx;
    border: none;
  }
}

.data-list {
  padding: 0 20rpx;
  
  .data-item {
    display: flex;
    justify-content: space-between;
    align-items: center;
    background: #ffffff;
    border-radius: 16rpx;
    padding: 24rpx;
    margin-bottom: 20rpx;
    box-shadow: 0 4rpx 16rpx rgba(0,0,0,0.06);
    
    .item-info {
      flex: 1;
      
      .item-name {
        font-size: 30rpx;
        font-weight: bold;
        color: $ink-black;
        margin-bottom: 12rpx;
      }
      
      .item-meta {
        display: flex;
        flex-wrap: wrap;
        
        text {
          padding: 4rpx 12rpx;
          margin-right: 12rpx;
          margin-bottom: 8rpx;
          font-size: 22rpx;
          color: $ink-gray;
          background: rgba($ink-black, 0.06);
          border-radius: 8rpx;
        }
      }
    }
    
    .item-actions {
      display: flex;
      flex-direction: column;
      
      .action-btn {
        padding: 8rpx 24rpx;
        margin-top: 12rpx;
        font-size: 24rpx;
        border-radius: 8rpx;
        border: none;
        
        &.edit {
          color: #ffffff;
          background: $ink-black;
        }
        
        &.delete {
          color: #ffffff;
          background: $accent-red;
        }
      }
    }
  }
}

.empty, .loading {
  text-align: center;
  padding: 100rpx 0;
  color: $ink-light;
  font-size: 28rpx;
}
</style>
