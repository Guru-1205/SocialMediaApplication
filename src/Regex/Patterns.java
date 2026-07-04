package Regex;

public class Patterns {
    public static final String PASSWORD_PATTERN =
            "^(?=.*[0-9])" +           // at least one digit
                    "(?=.*[a-z])" +            // at least one lowercase letter
                    "(?=.*[A-Z])" +            // at least one uppercase letter
                    "(?=.*[@#$%^&+=!])" +      // at least one special character
                    "(?=\\S+$)" +              // no whitespace
                    ".{6,}$";
    public static final String EMAIL_PATTERN =
            "^[a-zA-Z0-9]+@gmail\\.com$";

}
