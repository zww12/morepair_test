package humaneval.buggy;

public class CHANGE_BASE {
    public static String change_base(int x, int base) {
        String sx = "";
        String result = "";

        while (x > 0) {
            sx = sx + x % base;
            x = x - x / base;
        }
        
        for(int i = 0; i < sx.length(); i++) {
            result = result + DIGITS[sx.charAt(i) - '0'];
        }
        return result;
    }

        private static final String[] DIGITS = {
            "", "1", "2", "3", "4", "5", "6", "7", "8", "9", "A", "B", "C", "D", "E", "F"};
}
