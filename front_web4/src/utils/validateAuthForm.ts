export interface ValidationResult {
    isValid: boolean;
    message?: string;
}

export function validateUsername(username: string): ValidationResult {
    if (!username.trim()) {
        return { isValid: false, message: "Заполните поле логина" };
    }
    if (!/^[A-Za-z]+$/.test(username)) {
        return { isValid: false, message: "Логин должен содержать только английские буквы" };
    }
    return { isValid: true };
}

export function validatePassword(password: string): ValidationResult {
    if (!password.trim()) {
        return { isValid: false, message: "Заполните поле пароль" };
    }
    if (password.length < 4) {
        return { isValid: false, message: "Пароль должен содержать минимум 4 символа" };
    }
    return { isValid: true };
}

export function validatePasswordMatch(password: string, confirmPassword: string): ValidationResult {
    if (password !== confirmPassword) {
        return { isValid: false, message: "Пароли не совпадают" };
    }
    return { isValid: true };
}