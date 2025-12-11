<script setup lang="ts">
import "./table.css";
import { onMounted } from "vue";
import { usePointsStore } from "@/utils/usePointsStore";

const { points, getResults } = usePointsStore();

onMounted(async () => {
  try {
    await getResults();
  } catch (err) {
    console.error("Ошибка получения точек:", err);
  }
});
</script>

<template>
  <div class="table-container">
    <table class="points-table">
      <thead>
      <tr>
        <th>X</th>
        <th>Y</th>
        <th>R</th>
        <th>Время выполнения (мс)</th>
        <th>Время</th>
        <th>Попадание</th>
      </tr>
      </thead>
      <tbody>
      <tr v-for="point in points" :key="point.id">
        <td>{{ point.x }}</td>
        <td>{{ point.y }}</td>
        <td>{{ point.r }}</td>
        <td>{{ point.execTime }}</td>
        <td>{{ point.nowTime }}</td>
        <td>{{ point.result ? "✅" : "❌" }}</td>
      </tr>
      </tbody>
    </table>
  </div>
</template>
