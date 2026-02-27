<template>
  <div id="app">
    <!-- 导航栏 -->
    <div class="header">
      <div class="nav-container">
        <div class="logo">
          <h2>🍽️ 美食分享平台</h2>
        </div>
        <div class="user-info">
          <!-- 如果已登录，显示欢迎语和退出按钮 -->
          <span v-if="userInfo">欢迎，{{ userInfo.username }}！</span>
          <button v-if="userInfo" class="logout-btn" @click="logout">退出</button>

          <!-- 如果未登录，显示登录和注册按钮 -->
          <div v-else class="auth-buttons">
            <!-- 注意：这里改回了 router-link，确保能跳转 -->
            <router-link to="/login" class="login-btn">登录</router-link>
            <router-link to="/register" class="register-btn">注册</router-link>
          </div>
        </div>
      </div>
    </div>

    <!-- 美食列表 -->
    <div class="container">
      <h1 class="title">今日推荐</h1>
      <div class="food-list">
        <div v-for="food in foodList" :key="food.id" class="food-card" @click="viewDetail(food.id)">
          <div class="food-image">
            <img :src="getImagePath(food.image)" :alt="food.name" />
          </div>
          <div class="food-content">
            <h3>{{ food.name }}</h3>
            <p class="description">{{ food.description }}</p>
            <div class="food-meta">
              <span class="category">{{ food.category }}</span>
              <div class="stats">
                <span class="stat-item">👁️ {{ food.viewCount || 0 }}</span>
                <span class="stat-item">❤️ {{ food.likeCount || 0 }}</span>
                <span class="stat-item">{{ formatDate(food.createTime) }}</span>
              </div>
            </div>
          </div>
        </div>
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
      userInfo: null,
      foodList: [
        {
          id: 1,
          name: "经典红烧肉",
          description: "色泽红亮，肥而不腻，入口即化，家常菜中的硬菜！",
          image: "hongshaorou.jpg", // 确保图片已放入 public/images/
          category: "中餐",
          viewCount: 150,
          likeCount: 120,
          createTime: "2024-01-15"
        },
        {
          id: 2,
          name: "番茄肉酱意面",
          description: "酸甜开胃，Q弹爽滑，西餐入门必学。",
          image: "yidalimian.jpg",
          category: "西餐",
          viewCount: 98,
          likeCount: 89,
          createTime: "2024-01-14"
        },
        {
          id: 3,
          name: "提拉米苏",
          description: "咖啡酒香与奶油的完美结合，意式经典甜点",
          image: "tilamisu.jpg",
          category: "甜品",
          viewCount: 200,
          likeCount: 180,
          createTime: "2024-01-10"
        }
      ]
    }
  },
  mounted() {
    const user = localStorage.getItem('user');
    if (user) {
      this.userInfo = JSON.parse(user);
    }
  },
  methods: {
    logout() {
      localStorage.removeItem('user');
      this.userInfo = null;
      this.$router.push('/login');
    },
    viewDetail(id) {
      // 模拟跳转详情页
      this.$router.push(`/detail/${id}`);
    },
    formatDate(dateStr) {
      return dateStr.split(' ')[0]; // 简单处理日期显示
    }
  }
}
</script>

<!-- 引入外部CSS文件 -->
<style>
@import '@/assets/style.css';
</style>