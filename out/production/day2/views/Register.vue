<template>
  <div class="register-container">
    <h2>注册新账号</h2>

    <div class="form">
      <div class="form-group">
        <label>用户名：</label>
        <input
            type="text"
            v-model="form.username"
            placeholder="请输入用户名（唯一）"
            @keyup.enter="handleRegister"
        />
        <span v-if="errors.username" class="error">{{ errors.username }}</span>
      </div>

      <div class="form-group">
        <label>密码：</label>
        <input
            type="password"
            v-model="form.password"
            placeholder="请输入密码"
            @keyup.enter="handleRegister"
        />
        <span v-if="errors.password" class="error">{{ errors.password }}</span>
      </div>

      <div class="form-group">
        <label>确认密码：</label>
        <input
            type="password"
            v-model="form.confirmPassword"
            placeholder="请再次输入密码"
            @keyup.enter="handleRegister"
        />
        <span v-if="errors.confirmPassword" class="error">{{ errors.confirmPassword }}</span>
      </div>

      <div class="form-group">
        <label>昵称：</label>
        <input
            type="text"
            v-model="form.nickname"
            placeholder="请输入昵称"
            @keyup.enter="handleRegister"
        />
      </div>

      <button @click="handleRegister" class="register-btn">注册</button>

      <p class="login-link">
        已有账号？<a @click="goLogin">去登录</a>
      </p>
    </div>
  </div>
</template>

<script>
import axios from 'axios';

export default {
  name: 'Register',
  data() {
    return {
      form: {
        username: '',
        password: '',
        confirmPassword: '',
        nickname: ''
      },
      errors: {
        username: '',
        password: '',
        confirmPassword: ''
      }
    }
  },
  methods: {
    validateForm() {
      let isValid = true;
      this.errors = { username: '', password: '', confirmPassword: '' };

      // 用户名验证
      if (!this.form.username.trim()) {
        this.errors.username = '用户名不能为空';
        isValid = false;
      } else if (this.form.username.length < 3) {
        this.errors.username = '用户名至少3个字符';
        isValid = false;
      }

      // 密码验证
      if (!this.form.password) {
        this.errors.password = '密码不能为空';
        isValid = false;
      } else if (this.form.password.length < 6) {
        this.errors.password = '密码至少6位';
        isValid = false;
      }

      // 确认密码验证
      if (this.form.password !== this.form.confirmPassword) {
        this.errors.confirmPassword = '两次密码不一致';
        isValid = false;
      }

      return isValid;
    },

    async handleRegister() {
      // 1. 表单验证
      if (!this.validateForm()) {
        return;
      }

      // 2. 准备数据（不发送确认密码字段）
      const userData = {
        username: this.form.username,
        password: this.form.password,
        nickname: this.form.nickname || this.form.username // 如果没填昵称，默认用用户名
      };

      try {
        console.log('正在注册，数据：', userData);

        const response = await axios.post('http://localhost:8080/api/user/register', userData);
        console.log('注册返回：', response.data);

        if (response.data.success) {
          alert('注册成功！');

          // 3. 自动登录（可选）
          // 你可以选择注册成功后自动登录，或者让用户去登录页手动登录
          // 这里我们直接跳转到登录页
          this.$router.push('/login');
        } else {
          alert('注册失败：' + response.data.message);
        }
      } catch (error) {
        console.error('注册失败：', error);
        alert('注册失败，请稍后重试');
      }
    },

    goLogin() {
      this.$router.push('/login');
    }
  }
}
</script>

<style scoped>
.register-container {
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

.form-group {
  margin-bottom: 20px;
}

.form-group label {
  display: block;
  margin-bottom: 8px;
  color: #555;
  font-weight: bold;
}

.form-group input {
  width: 100%;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 16px;
  box-sizing: border-box;
}

.form-group input:focus {
  border-color: #3498db;
  outline: none;
}

.error {
  color: #e74c3c;
  font-size: 14px;
  margin-top: 5px;
  display: block;
}

.register-btn {
  width: 100%;
  padding: 12px;
  background-color: #2ecc71;
  color: white;
  border: none;
  border-radius: 4px;
  font-size: 16px;
  cursor: pointer;
  transition: background-color 0.3s;
}

.register-btn:hover {
  background-color: #27ae60;
}

.login-link {
  text-align: center;
  margin-top: 20px;
  color: #666;
}

.login-link a {
  color: #3498db;
  text-decoration: none;
  cursor: pointer;
}

.login-link a:hover {
  text-decoration: underline;
}
</style>