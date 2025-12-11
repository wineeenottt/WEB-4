<script setup lang="ts">
import "./mainPage.css"
import { ref } from "vue";
import { useLogout } from "@/composables/useLogout";
import { useIdleTimeout } from "@/utils/useIdleTimeout";

import PointForm from "@/components/forms/pointForm/PointForm.vue";
import Graph from "@/components/graph/Graph.vue";
import Table from "@/components/table/Table.vue";
import startImage from "@/assets/main.jpg";

const currentR = ref("3");
const { logout } = useLogout();

useIdleTimeout(30);
</script>

<template>
  <div class="main-page" :style="{ backgroundImage: `url(${startImage})` }">
    <div class="lgt-button">
      <button @click="logout" class="logout-btn">Выйти из аккаунта</button>
    </div>
    <div class="content-wrapper">
      <div class="main-form">
        <PointForm v-model:r="currentR" />
      </div>
      <div class="graph-svg">
        <Graph :r="currentR" />
      </div>
      <div class="table"><Table/></div>
    </div>
  </div>
</template>
