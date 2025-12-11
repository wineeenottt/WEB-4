<script setup lang="ts">
import "./header.css"
import type { HeaderProps } from "@/utils/header";

const props = defineProps<HeaderProps>()
</script>

<template>
  <header class="header">
    <div>{{ props.name }}</div>
    <div>Группа {{ props.group }}</div>
    <div>Вариант {{ props.variant }}</div>
  </header>
</template>

