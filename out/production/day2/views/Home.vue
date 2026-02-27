<template>
  <div id="app">
    <!-- 顶部导航栏 -->
    <nav class="navbar">
      <div class="nav-left">
        <h1>🍔 美食分享平台</h1>
      </div>
      <div class="nav-right">
        <div v-if="currentUser" class="user-info">
          <span>欢迎，{{ currentUser.nickname }}！</span>
          <img :src="currentUser.avatar" class="avatar" alt="头像" />
          <button @click="logout" class="logout-btn">退出</button>
        </div>
        <div v-else>
          <button @click="goLogin" class="login-btn">登录</button>
          <button @click="goRegister" class="register-btn">注册</button>
        </div>
      </div>
    </nav>

    <!-- 原来的美食列表（保持原样） -->
    <div class="container">
      <h2 style="text-align: center; color: #333; margin-top: 20px;">美食列表</h2>
      <div style="max-width: 800px; margin: 20px auto; padding: 20px; box-shadow: 0 0 10px rgba(0,0,0,0.1);">
        <table style="width: 100%; border-collapse: collapse; text-align: left;">
          <thead>
          <tr style="background-color: #f4f4f9; border-bottom: 2px solid #ddd;">
            <th style="padding: 12px;">ID</th>
            <th style="padding: 12px;">美食名称</th>
            <th style="padding: 12px;">分类</th>
            <th style="padding: 12px;">浏览量</th>
            <th style="padding: 12px;">点赞数</th>
            <th style="padding: 12px;">发布时间</th>
          </tr>
          </thead>
          <tbody>
          <tr v-for="item in foods" :key="item.id" style="border-bottom: 1px solid #eee;">
            <td style="padding: 12px;">{{ item.id }}</td>
            <td style="padding: 12px;">{{ item.title }}</td>
            <td style="padding: 12px;">{{ item.category }}</td>
            <td style="padding: 12px; color: #3498db;">{{ item.viewCount }}</td>
            <td style="padding: 12px; color: #e74c3c;">{{ item.likeCount }}</td>
            <td style="padding: 12px;">{{ formatDate(item.createTime) }}</td>
          </tr>
          </tbody>
        </table>
      </div>
    </div>
  </div>
</template>

<script>
import axios from 'axios';

export default {
  name: 'App',
  data() {
    return {
      foods: [],
      currentUser: null
    }
  },
  created() {
    // 页面加载时检查本地是否有登录信息
    const userStr = localStorage.getItem('user');
    if (userStr) {
      this.currentUser = JSON.parse(userStr);
    }
    // 加载美食列表
    this.loadFoods();
  },
  methods: {
    async loadFoods() {
      try {
        const response = await axios.get('http://localhost:8080/list');
        this.foods = response.data;
      } catch (error) {
        console.error('加载美食列表失败:', error);
      }
    },
    formatDate(dateTimeStr) {
      if (!dateTimeStr) return '';
      return dateTimeStr.split('T')[0];
    },
    goLogin() {
      window.location.href = '/login'; // 或者用 this.$router.push('/login')
    },
    goRegister() {
      this.$router.push('/register');
    },
    logout() {
      localStorage.removeItem('user');
      this.currentUser = null;
      alert('已退出登录');
    }
  }
}
</script>

<style>
/* 导航栏样式 */
.navbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 30px;
  background-color: #2c3e50;
  color: white;
  box-shadow: 0 2px 5px rgba(0,0,0,0.1);
}

.nav-left h1 {
  margin: 0;
  font-size: 24px;
  color: white;
}

.nav-right button {
  padding: 8px 16px;
  margin-left: 10px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-weight: bold;
}

.login-btn {
  background-color: #3498db;
  color: white;
}

.register-btn {
  background-color: #2ecc71;
  color: white;
}

.logout-btn {
  background-color: #e74c3c;
  color: white;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 10px;
}

.avatar {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  border: 2px solid white;
}

/* 主容器 */
.container {
  padding: 20px;
}
</style>