package util;

public class ValidatorUtil {
    public static boolean validateName (String name) {
        return name.matches ("[A-Z][a-z]+[ ][A-Z][a-z]+");
    }

    public static boolean validateAge (String age) {
        return age.matches ("[0-9]{1,3}");
    }
}