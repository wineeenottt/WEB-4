import { ref, watch } from "vue";
import { useRouter } from "vue-router";
import { authSignIn } from "@/composables/authUser";
import { validateUsername, validatePassword, validatePasswordMatch } from "@/utils/validateAuthForm";

export function useAuthForm() {
    const router = useRouter();

    const isLogin = ref(true);
    const username = ref("");
    const password = ref("");
    const confirmPassword = ref("");
    const { login, register, message } = authSignIn();

    const clearMessage = () => (message.value = "");

    watch(isLogin, () => clearMessage());

    const handleLogin = async () => {
        clearMessage();

        const usernameValidation = validateUsername(username.value);
        if (!usernameValidation.isValid) {
            message.value = usernameValidation.message!;
            return;
        }

        const passwordValidation = validatePassword(password.value);
        if (!passwordValidation.isValid) {
            message.value = passwordValidation.message!;
            return;
        }

        try {
            await login(username.value, password.value);
            router.push("/main");
        } catch (err) {
            console.error(err);
        }
    };

    const handleRegister = async () => {
        clearMessage();

        const usernameValidation = validateUsername(username.value);
        if (!usernameValidation.isValid) {
            message.value = usernameValidation.message!;
            return;
        }

        const passwordValidation = validatePassword(password.value);
        if (!passwordValidation.isValid) {
            message.value = passwordValidation.message!;
            return;
        }

        const matchValidation = validatePasswordMatch(password.value, confirmPassword.value);
        if (!matchValidation.isValid) {
            message.value = matchValidation.message!;
            return;
        }

        try {
            await register(username.value, password.value);
            isLogin.value = true;
        } catch (err) {
            console.error(err);
        }
    };

    const switchForm = () => {
        isLogin.value = !isLogin.value;
        clearMessage();
    };

    return {
        isLogin,
        username,
        password,
        confirmPassword,
        message,
        handleLogin,
        handleRegister,
        switchForm,
        clearMessage
    };
}
