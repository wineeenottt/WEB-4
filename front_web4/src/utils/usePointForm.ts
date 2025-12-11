import { ref } from "vue";
import { validateX, validateY, validateR } from "@/utils/validatePoint";

export function usePointForm() {
    const x = ref("");
    const y = ref("");
    const r = ref("3");
    const message = ref("");

    function onBlurX() {
        const val = validateX(x.value);
        if (!val && val !== 0) {
            x.value = "";
            message.value = "X должен быть в диапазоне [-3;3]";
        } else {
            x.value = val?.toString() || "";
            message.value = "";
        }
    }

    function onBlurY() {
        const val = validateY(y.value);
        if (!val && val !== 0) {
            y.value = "";
            message.value = "Y должен быть в диапазоне [-5;5]";
        } else {
            y.value = val?.toString() || "";
            message.value = "";
        }
    }

    function onBlurR() {
        const val = validateR(r.value);
        if (val.toString() !== r.value) {
            message.value = "R должен быть в диапазоне [1;3]. Установлено значение 3";
        } else {
            message.value = "";
        }
        r.value = val.toString();
    }

    function clearForm() {
        x.value = "";
        y.value = "";
        r.value = "3";
        message.value = "";
    }

    return {
        x,
        y,
        r,
        message,
        onBlurX,
        onBlurY,
        onBlurR,
        clearForm,
    };
}