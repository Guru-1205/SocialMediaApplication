package Validator;

import Model.User;
import java.util.Map;
import java.util.regex.Pattern;

import static Regex.Patterns.EMAIL_PATTERN;
import static Regex.Patterns.PASSWORD_PATTERN;

public class UserValidator {
    public static String validate(String username, String password, String email, Map<String, User> users) {
        String result;
        result = validateUserExists(username, users);
        if(result != null){
            return result;
        }
        result = validateEmail(email);
        if(result != null){
            return result;
        }
        result = validatePassword(password);
        if(result != null){
            return result;
        }
        return null;
    }
    public static String validateUserExists(String username, Map<String, User> users) {
        if(users.containsKey(username)){
            return "Username already exists";
        }
        return null;
    }
    public static String validatePassword(String password){
        if(Pattern.matches(PASSWORD_PATTERN, password)){
            return null;
        }
        return "Password doesnt meet the pattern";
    }

    public static String validateEmail(String email){
        if(Pattern.matches(EMAIL_PATTERN, email)){
            return null;
        }
        return "Email doesn't meet the pattern";
    }
}
