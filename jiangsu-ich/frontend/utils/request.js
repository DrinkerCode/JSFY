// 请求封装
const BASE_URL = 'http://localhost:8080'

export const request = {
  async get(url, params = {}) {
    return await this.request('GET', url, null, params)
  },
  
  async post(url, data = {}) {
    return await this.request('POST', url, data)
  },
  
  async put(url, data = {}) {
    return await this.request('PUT', url, data)
  },
  
  async delete(url, data = {}) {
    return await this.request('DELETE', url, data)
  },
  
  async request(method, url, data = null, params = {}) {
    return new Promise((resolve, reject) => {
      uni.request({
        url: BASE_URL + url,
        method: method,
        data: data,
        header: {
          'Content-Type': 'application/json'
        },
        success: (res) => {
          if (res.statusCode === 200) {
            resolve(res.data)
          } else {
            uni.showToast({
              title: `请求失败：${res.statusCode}`,
              icon: 'none'
            })
            reject(res)
          }
        },
        fail: (err) => {
          console.error('请求错误:', err)
          uni.showToast({
            title: '网络错误，请稍后重试',
            icon: 'none'
          })
          reject(err)
        }
      })
    })
  }
}
