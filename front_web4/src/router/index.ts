import { createRouter, createWebHistory } from "vue-router";
import StartPage from "@/pages/startPage/StartPage.vue";
import MainPage from "@/pages/mainPage/MainPage.vue";
import { isAuthenticated } from "@/composables/flagAuth";

const routes = [
    { path: "/", component: StartPage },
    { path: "/main", component: MainPage, meta: { requiresAuth: true } },
];

const router = createRouter({
    history: createWebHistory(),
    routes,
});

router.beforeEach((to, _, next) => {
    if (to.meta.requiresAuth && !isAuthenticated.value) {
        next("/");
    } else {
        next();
    }
});

export default router;
