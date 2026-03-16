<template>
  <view class="container">
    <view class="form-section">
      <view class="form-item">
        <text class="label">项目名称 *</text>
        <input class="input" v-model="form.name" placeholder="请输入项目名称" />
      </view>
      
      <view class="form-item">
        <text class="label">所属地市 *</text>
        <picker :range="cities" @change="onCityChange" :value="cityIndex">
          <view class="picker">{{ form.city || '请选择地市' }}</view>
        </picker>
      </view>
      
      <view class="form-item">
        <text class="label">非遗类别 *</text>
        <picker :range="categories" @change="onCategoryChange" :value="categoryIndex">
          <view class="picker">{{ form.category || '请选择类别' }}</view>
        </picker>
      </view>
      
      <view class="form-item">
        <text class="label">保护级别 *</text>
        <picker :range="levels" @change="onLevelChange" :value="levelIndex">
          <view class="picker">{{ form.level || '请选择级别' }}</view>
        </picker>
      </view>
      
      <view class="form-item">
        <text class="label">传承人</text>
        <input class="input" v-model="form.inheritor" placeholder="请输入传承人姓名" />
      </view>
      
      <view class="form-item">
        <text class="label">申报年份</text>
        <input class="input" type="number" v-model="form.declareYear" placeholder="请输入申报年份" />
      </view>
      
      <view class="form-item">
        <text class="label">项目简介</text>
        <textarea class="textarea" v-model="form.description" placeholder="请输入项目简介" maxlength="500" />
      </view>
      
      <view class="form-item">
        <text class="label">详细内容</text>
        <textarea class="textarea" v-model="form.content" placeholder="请输入详细内容" />
      </view>
      
      <view class="form-item">
        <text class="label">图片URL</text>
        <input class="input" v-model="form.imageUrl" placeholder="请输入图片URL" />
      </view>
      
      <view class="form-actions">
        <button class="btn btn-cancel" @click="goBack">取消</button>
        <button class="btn btn-submit" @click="handleSubmit">提交</button>
      </view>
    </view>
  </view>
</template>

<script>
import { request } from '@/utils/request.js'

export default {
  data() {
    return {
      id: null,
      cities: ['南京市', '无锡市', '徐州市', '常州市', '苏州市', '南通市', '连云港市', '淮安市', '盐城市', '扬州市', '镇江市', '泰州市', '宿迁市'],
      categories: ['传统技艺', '传统美术', '传统戏剧', '曲艺', '传统音乐', '民俗', '民间文学', '传统体育', '传统医药'],
      levels: ['世界级', '国家级', '省级', '市级', '县级'],
      cityIndex: -1,
      categoryIndex: -1,
      levelIndex: -1,
      form: {
        name: '',
        city: '',
        category: '',
        level: '',
        inheritor: '',
        declareYear: '',
        description: '',
        content: '',
        imageUrl: '',
        longitude: '',
        latitude: '',
        sortOrder: 0
      }
    }
  },
  
  onLoad(options) {
    if (options.id) {
      this.id = options.id
      this.loadDetail()
    }
  },
  
  methods: {
    async loadDetail() {
      try {
        const res = await request.get(`/api/ich/${this.id}`)
        if (res.code === 200) {
          const data = res.data
          this.form = { ...data }
          
          // 设置选择器索引
          this.cityIndex = this.cities.indexOf(data.city)
          this.categoryIndex = this.categories.indexOf(data.category)
          this.levelIndex = this.levels.indexOf(data.level)
        }
      } catch (error) {
        uni.showToast({ title: '加载失败', icon: 'none' })
      }
    },
    
    onCityChange(e) {
      this.cityIndex = e.detail.value
      this.form.city = this.cities[this.cityIndex]
    },
    
    onCategoryChange(e) {
      this.categoryIndex = e.detail.value
      this.form.category = this.categories[this.categoryIndex]
    },
    
    onLevelChange(e) {
      this.levelIndex = e.detail.value
      this.form.level = this.levels[this.levelIndex]
    },
    
    async handleSubmit() {
      // 验证必填项
      if (!this.form.name || !this.form.city || !this.form.category || !this.form.level) {
        uni.showToast({ title: '请填写必填项', icon: 'none' })
        return
      }
      
      try {
        let res
        if (this.id) {
          res = await request.put('/api/ich', this.form)
        } else {
          res = await request.post('/api/ich', this.form)
        }
        
        if (res.code === 200) {
          uni.showToast({ 
            title: this.id ? '更新成功' : '保存成功', 
            icon: 'success' 
          })
          setTimeout(() => {
            uni.navigateBack()
          }, 1500)
        } else {
          uni.showToast({ title: res.message || '操作失败', icon: 'none' })
        }
      } catch (error) {
        uni.showToast({ title: '操作失败', icon: 'none' })
      }
    },
    
    goBack() {
      uni.navigateBack()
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
  padding: 30rpx;
}

.form-section {
  background: #ffffff;
  border-radius: 16rpx;
  padding: 30rpx;
  
  .form-item {
    margin-bottom: 30rpx;
    
    .label {
      display: block;
      font-size: 28rpx;
      color: $ink-black;
      font-weight: 500;
      margin-bottom: 16rpx;
    }
    
    .input, .textarea, .picker {
      width: 100%;
      padding: 20rpx;
      font-size: 28rpx;
      color: $ink-dark;
      background: $paper-bg;
      border-radius: 12rpx;
      box-sizing: border-box;
    }
    
    .textarea {
      height: 200rpx;
      line-height: 1.6;
    }
    
    .picker {
      height: 88rpx;
      line-height: 88rpx;
      color: $ink-gray;
    }
  }
  
  .form-actions {
    display: flex;
    justify-content: space-between;
    margin-top: 40rpx;
    
    .btn {
      flex: 1;
      height: 88rpx;
      line-height: 88rpx;
      font-size: 30rpx;
      border-radius: 12rpx;
      border: none;
      
      &.btn-cancel {
        margin-right: 20rpx;
        color: $ink-gray;
        background: rgba($ink-black, 0.08);
      }
      
      &.btn-submit {
        color: #ffffff;
        background: linear-gradient(135deg, $ink-black, $ink-dark);
      }
    }
  }
}
</style>
