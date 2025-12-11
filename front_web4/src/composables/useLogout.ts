import { useRouter } from "vue-router";
import { authToken } from "@/composables/flagAuth";


export function useLogout() {
    const router = useRouter();

    const logout = async (): Promise<void> => {
        try {
            if (!authToken.value) {
                await router.push("/");
                return;
            }

            const response = await fetch("http://localhost:4070/WEB_LAB4-1.0-SNAPSHOT/api/auth/logout", {
                method: "POST",
                headers: {
                    "Authorization": `Bearer ${authToken.value}`,
                    "Content-Type": "application/json",
                },
            });

            if (!response.ok) {
                const errorText = await response.text();
                console.error(errorText);
            } else {
                console.log("Logout");
            }
        } catch (err) {
            console.error(err);
        } finally {
            authToken.value = null;
            localStorage.removeItem("authToken");
            await router.push("/");
        }
    };

    return { logout };
}