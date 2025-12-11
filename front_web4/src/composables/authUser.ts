import {ref} from "vue"
import { isAuthenticated, authToken } from "@/composables/flagAuth";

export function authSignIn() {
    const message = ref<string>("");

    const login = async (username: string, password: string) => {
        const response = await fetch("http://localhost:4070/WEB_LAB4-1.0-SNAPSHOT/api/auth/login", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ username, password })
        });

        if (response.ok) {
            const data = await response.json();
            authToken.value = data.token;
            isAuthenticated.value = true;
            return data;
        } else {
            const error = await response.json();
            message.value = error.message;
            throw new Error(error.message);
        }
    };

    const register = async (username: string, password: string) => {
        const response = await fetch("http://localhost:4070/WEB_LAB4-1.0-SNAPSHOT/api/auth/register", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ username, password })
        });

        if (response.ok) {
            return await response.json();
        } else {
            const error = await response.json();
            message.value = error.message;
            throw new Error(error.message);
        }
    };

    return { login, register, message };
}
