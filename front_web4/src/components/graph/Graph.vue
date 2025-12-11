<script setup lang="ts">
import "./graph.css";
import "./graph.css";
import { toRef } from "vue";
import { useGraph } from "@/utils/useGraph";

const props = defineProps<{ r: string }>();

const rRef = toRef(props, "r");

const {
  RLabel,
  RHalfLabel,
  MinusRLabel,
  MinusRHalfLabel,
  displayPoints,
  toSvgCoords,
  handleSvgClick,
  isPointInside,
} = useGraph(rRef);
</script>

<template>
  <div class="graph-container">
    <svg @click="handleSvgClick" width="600" height="600" viewBox="0 0 600 600" xmlns="http://www.w3.org/2000/svg">
      <line x1="37.5" y1="300" x2="562.5" y2="300" stroke="#191970" stroke-width="3" stroke-opacity="3" />
      <line x1="300" y1="37.5" x2="300" y2="562.5" stroke="#191970" stroke-width="3" stroke-opacity="3" />
      <polygon points="570,300 562.5,292.5 562.5,307.5" fill="#191970" />
      <polygon points="300,30 307.5,37.5 292.5,37.5" fill="#191970" />
      <text x="570" y="322.5" fill="#191970" font-size="14" font-weight="900">x</text>
      <text x="277.5" y="30" fill="#191970" font-size="14" font-weight="900">y</text>
      <rect x="300" y="187.5" width="225" height="112.5" fill="#66d9e8" fill-opacity="0.45" stroke="#66d9e8" stroke-width="3" />
      <path d="M300 300 L525 300 A225 225 0 0 1 300 525 Z" fill="#ff85a2" fill-opacity="0.45" stroke="#ff85a2" stroke-width="3" />
      <polygon points="300,300 187.5,300 300,75" fill="#ffde7d" fill-opacity="0.45" stroke="#ffde7d" stroke-width="3" />
      <line x1="525" x2="525" y1="292.5" y2="307.5" stroke="#191970" stroke-opacity="3" />
      <line x1="412.5" x2="412.5" y1="292.5" y2="307.5" stroke="#191970" stroke-opacity="3" />
      <line x1="187.5" x2="187.5" y1="292.5" y2="307.5" stroke="#191970" stroke-opacity="3" />
      <line x1="75" x2="75" y1="292.5" y2="307.5" stroke="#191970" stroke-opacity="3" />
      <line x1="307.5" x2="292.5" y1="187.5" y2="187.5" stroke="#191970" stroke-opacity="3" />
      <line x1="307.5" x2="292.5" y1="75" y2="75" stroke="#191970" stroke-opacity="3" />
      <line x1="307.5" x2="292.5" y1="412.5" y2="412.5" stroke="#191970" stroke-opacity="3" />
      <line x1="307.5" x2="292.5" y1="525" y2="525" stroke="#191970" stroke-opacity="3" />
      <text x="517.5" y="285" fill="#191970" font-size="12" font-weight="900">{{ RLabel }}</text>
      <text x="405" y="285" fill="#191970" font-size="12" font-weight="900">{{ RHalfLabel }}</text>
      <text x="172.5" y="285" fill="#191970" font-size="12" font-weight="900">{{ MinusRHalfLabel }}</text>
      <text x="60" y="285" fill="#191970" font-size="12" font-weight="900">{{ MinusRLabel }}</text>
      <text x="315" y="195" fill="#191970" font-size="12" font-weight="900">{{ RHalfLabel }}</text>
      <text x="315" y="82.5" fill="#191970" font-size="12" font-weight="900">{{ RLabel }}</text>
      <text x="315" y="420" fill="#191970" font-size="12" font-weight="900">{{ MinusRHalfLabel }}</text>
      <text x="315" y="532.5" fill="#191970" font-size="12" font-weight="900">{{ MinusRLabel }}</text>
      <circle
          v-for="(p, i) in displayPoints"
          :key="i"
          :cx="toSvgCoords(p.x, p.y).sx"
          :cy="toSvgCoords(p.x, p.y).sy"
          r="6"
          :fill="isPointInside(p.x, p.y) ? '#008000' : '#ff0000'"
      />
    </svg>
  </div>
</template>