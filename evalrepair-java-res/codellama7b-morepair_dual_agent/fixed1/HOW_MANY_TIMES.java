package humaneval.buggy;

public class HOW_MANY_TIMES {
    public static int how_many_times(String string, String substring) {
        if (string == null || substring == null) {
            return -1;
        }
        int times = 0;
        for (int i = 0; i < string.length() - substring.length(); i += 1) {
            if (string.substring(i, i + substring.length()).equals(substring)){
                times += 1;
            }
        }
        return times;
    }
}
