<template>
  <div class="login-container">
    <h2>登录</h2>
    <!-- 方案A：用 div 替代 form -->
    <div>
      <div class="input-group">
        <label for="username">用户名：</label>
        <input type="text" id="username" v-model="form.username" required>
      </div>
      <div class="input-group">
        <label for="password">密码：</label>
        <input type="password" id="password" v-model="form.password" required>
      </div>
      <!-- 重点：直接绑定点击事件 -->
      <button @click="handleLogin" class="login-btn">登录</button>
    </div>


    <!-- 在登录表单下面添加 -->
    <div class="register-link">
      <p>还没有账号？<a href="#" @click.prevent="goRegister">立即注册</a></p>
    </div>



  </div>
</template>

<script>
import axios from 'axios';

export default {
  name: 'Login',
  data() {
    return {
      form: {
        username: '',
        password: ''
      }
    }
  },
  methods: {
    // Login.vue 中的 handleLogin 方法
    async handleLogin() {
      try {
        const response = await axios.post('http://localhost:8080/api/user/login', this.form);

        if (response.data) {
          alert('登录成功！');

          localStorage.setItem('user', JSON.stringify(response.data));

          // 关键修改：使用 Vue Router 跳转
          this.$router.push('/');
        } else {
          alert('用户名或密码错误！');
        }
      } catch (error) {
        console.error('登录失败:', error);
      }
    },
    goRegister() {
      this.$router.push('/register');
    }
    }
}
</script>

<style scoped>
.login-container {
  max-width: 400px;
  margin: 50px auto;
  padding: 30px;
  border: 1px solid #ddd;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0,0,0,0.1);
}

h2 {
  text-align: center;
  color: #333;
  margin-bottom: 30px;
}

.input-group {
  margin-bottom: 20px;
}

.input-group label {
  display: block;
  margin-bottom: 8px;
  color: #555;
  font-weight: bold;
}

.input-group input {
  width: 100%;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 16px;
}

.login-btn {
  width: 100%;
  padding: 12px;
  background-color: #3498db;
  color: white;
  border: none;
  border-radius: 4px;
  font-size: 16px;
  cursor: pointer;
  transition: background-color 0.3s;
}

.login-btn:hover {
  background-color: #2980b9;
}
</style>