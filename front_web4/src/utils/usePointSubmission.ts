import {ref} from "vue";
import { usePointForm } from "@/utils/usePointForm";
import { usePointsStore } from "@/utils/usePointsStore";

export function usePointSubmission() {
    const { x, y, r, message, onBlurX, onBlurY, onBlurR, clearForm } = usePointForm();

    const { checkPoint, clearResults, errorMessage } = usePointsStore();

    const submitPoint = async (): Promise<void> => {
        try {
            onBlurX();
            onBlurY();
            onBlurR();

            if (!x.value || !y.value || !r.value) {
                message.value = "Пожалуйста, заполните все поля!";
                return;
            }

            if (message.value) return;

            await checkPoint(x.value, y.value, r.value);

            clearForm();
            message.value = "";
        } catch (err) {
            console.error("Ошибка отправки точки:", err);
            message.value = (err as Error).message;
        }
    };

    const clearAll = async () => {
        try {
            await clearResults();
            clearForm();
        } catch (err) {
            console.error("Ошибка очистки:", err);
        }
    };

    return {
        x,
        y,
        r,
        message,
        onBlurX,
        onBlurY,
        onBlurR,
        submitPoint,
        clearAll,
        errorMessage
    };
}