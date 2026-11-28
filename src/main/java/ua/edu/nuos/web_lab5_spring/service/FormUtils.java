package ua.edu.nuos.web_lab5_spring.service;

public class FormUtils {
    private FormUtils() {
    }

    // порожнє необов'язкове поле зберігаємо як null, щоб не порушити unique (наприклад, номер квитка)
    public static String emptyToNull(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }

    // обов'язкове поле лише обрізаємо від пробілів (на порожність його вже перевірила валідація)
    public static String trim(String value) {
        return value == null ? null : value.trim();
    }
}
