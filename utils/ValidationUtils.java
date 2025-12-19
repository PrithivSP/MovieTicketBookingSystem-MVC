package utils;

import java.util.regex.Pattern;

public class ValidationUtils {


    private static final String EMAIL_PATTERN =
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";

    private static final String PHONE_PATTERN =
            "^[0-9]{10}$";

    private static final String PASSWORD_PATTERN =
            "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d@#$%^&+=!]{8,}$";


    public static boolean isValidEmail(String email) {
        if (email == null) return false;
        return email.matches(EMAIL_PATTERN);
    }


    public static boolean isValidPhone(String phone) {
        if (phone == null) return false;
        return phone.matches(PHONE_PATTERN);
    }

    public static boolean isValidPassword(String password) {
        if (password == null) return false;
        return password.matches(PASSWORD_PATTERN);
    }
}
