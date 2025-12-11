import { ref } from "vue";

export const isAuthenticated = ref(false);
export const authToken = ref<string | null>(null);
