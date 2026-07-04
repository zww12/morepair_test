package humaneval.fixed;

public class STRLEN {

    /**
     * This function returns the length of a string excluding the null terminator. If
     * the string is null, it returns -1.
     * 
     * @param string The given string. May be null.
     * @return The length of the string if it is not null, -1 if the string is null.
     */
    public static int strlen(String string) {
        if (string == null) {
            return -1;
        } else {            
            return string.length();
        }
    }
}
