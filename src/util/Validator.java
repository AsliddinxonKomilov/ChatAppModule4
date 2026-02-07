package util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Validator {
    public static boolean isValidEmail(String email){
        if (email == null) {
            throw new NullPointerException("Email can not be null");
        }
        Pattern pattern = Pattern.compile("^[A-Za-z0-9+_.-]+@gmail\\.com$");
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }
    public static boolean myPassword(String input){
        if (input == null) {
            throw new NullPointerException("Password can not be null");
        }
        Pattern pattern = Pattern.compile(".+");
        Matcher matcher = pattern.matcher(input);
        return matcher.matches();
    }
}
