<script setup lang="ts">
import "./authForm.css";
import { useAuthForm } from "@/utils/useAuthForm";

const {
  isLogin,
  username,
  password,
  confirmPassword,
  message,
  handleLogin,
  handleRegister,
  switchForm
} = useAuthForm();
</script>

<template>
  <div class="form-container">
    <div class="form">
      <h2>{{ isLogin ? 'Вход' : 'Регистрация' }}</h2>

      <div class="form-group">
        <label>Логин</label>
        <input type="text" placeholder="Введите логин" v-model="username" />
      </div>

      <div class="form-group">
        <label>Пароль</label>
        <input type="password" placeholder="Введите пароль" v-model="password" />
      </div>

      <div v-show="!isLogin" class="form-group">
        <label>Повторите пароль</label>
        <input type="password" placeholder="Повторите пароль" v-model="confirmPassword" />
      </div>

      <p v-if="message" class="error-message">{{ message }}</p>

      <div class="buttons">
        <button
            :class="isLogin ? 'login-btn' : 'register-btn'"
            @click="isLogin ? handleLogin() : handleRegister()"
        >
          {{ isLogin ? 'Войти' : 'Создать аккаунт' }}
        </button>
        <button class="switch-btn" @click="switchForm">
          {{ isLogin ? 'Создать аккаунт' : 'Назад ко входу' }}
        </button>
      </div>
    </div>
  </div>
</template>