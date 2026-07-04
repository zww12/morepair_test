package humaneval.buggy;

public class STRLEN {
    public static int strlen(String string){
        if (string == null || string.isEmpty()) {
            return 0;
        }
        return string.length();
    }
}
