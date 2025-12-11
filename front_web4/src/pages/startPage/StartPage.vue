<script setup lang="ts">
import Header from "@/components/header/Header.vue";
import "./startPage.css";
import startImage from "@/assets/start.jpg";
import AuthForm from "@/components/forms/startForm/AuthForm.vue";

</script>
<template>
  <div class="start-page" :style="{ backgroundImage: `url(${startImage})` }">
    <div class="header-container">
      <Header
          name="Косогова Мария Александровна"
          group="P3206"
          :variant="1126"
      />
    </div>
    <div class="form-container">
      <AuthForm />
    </div>
  </div>
</template>

