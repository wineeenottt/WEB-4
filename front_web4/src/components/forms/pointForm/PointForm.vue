<script setup lang="ts">
import "./pointForm.css";
import { defineProps, defineEmits } from "vue";
import { watch } from "vue";
import { usePointSubmission } from "@/utils/usePointSubmission";

const props = defineProps<{ r: string }>();
const emit = defineEmits<{ (e: "update:r", value: string): void }>();

const {
  x,
  y,
  r,
  message,
  onBlurX,
  onBlurY,
  onBlurR,
  submitPoint,
  clearAll,
  errorMessage,
} = usePointSubmission();

watch(() => props.r, (newVal) => {
  if (r.value !== newVal) {
    r.value = newVal;
  }
});

watch(r, (newVal) => {
  emit("update:r", newVal);
});
</script>

<template>
  <div class="point-form">
    <h2>Проверка точки</h2>

    <div class="form-group">
      <label>Введите X</label>
      <input type="text" v-model="x" placeholder="[-3;3]" @blur="onBlurX" />
    </div>

    <div class="form-group">
      <label>Введите Y</label>
      <input type="text" v-model="y" placeholder="[-5;5]" @blur="onBlurY" />
    </div>

    <div class="form-group">
      <label>Введите R</label>
      <input type="text" v-model="r" placeholder="[1;3]" @blur="onBlurR" />
    </div>

    <p v-if="message" class="error-message">{{ message }}</p>
    <p v-if="errorMessage" class="error-message">{{ errorMessage }}</p>

    <div class="buttons">
      <button class="check-btn" @click="submitPoint">Проверить</button>
      <button class="clear-btn" @click="clearAll">Очистить</button>
    </div>
  </div>
</template>