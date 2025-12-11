import { onMounted, onUnmounted, ref } from "vue";
import { useLogout } from "@/composables/useLogout";
import { authToken } from "@/composables/flagAuth";

export function useIdleTimeout(inactivityMinutes: number = 30) {
    const timeoutId = ref<NodeJS.Timeout | null>(null);
    const { logout } = useLogout();

    const resetTimer = () => {
        if (timeoutId.value) {
            clearTimeout(timeoutId.value);
        }
        timeoutId.value = setTimeout(() => {
            if (authToken.value) {
                console.warn(`Неактивность ${inactivityMinutes} минут — автоматический выход из сессии`);
                logout();
            }
        }, inactivityMinutes * 60 * 1000);
    };

    const onActivity = () => {
        resetTimer();
    };

    onMounted(() => {
        window.addEventListener("mousemove", onActivity);
        window.addEventListener("keydown", onActivity);
        window.addEventListener("click", onActivity);
        window.addEventListener("scroll", onActivity, { passive: true });

        resetTimer();
    });

    onUnmounted(() => {
        if (timeoutId.value) {
            clearTimeout(timeoutId.value);
        }
        window.removeEventListener("mousemove", onActivity);
        window.removeEventListener("keydown", onActivity);
        window.removeEventListener("click", onActivity);
        window.removeEventListener("scroll", onActivity);
    });

    return { resetTimer };
}