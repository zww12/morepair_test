package humaneval.bugfree;

public class MAKE_PALINDROM {
    public static String make_palindrom(String string) {
        String reverse = "";
        for (int i = string.length() - 1; i >= 0; i -= 1) {
            reverse += string.charAt(i);
        }
        return string + reverse.substring(0, string.length());
    }
}
