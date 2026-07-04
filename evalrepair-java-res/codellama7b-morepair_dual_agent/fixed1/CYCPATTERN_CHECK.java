package humaneval.correct;

public class CYCPATTERN_CHECK {
    public static boolean cycpattern_check(String a, String b) {
        int l = b.length();
        String pat = b;
        for (int i = 0; i < a.length() - l; i += 1) {
            int j = l;
            while (j-- > 0) {
                if (a.charAt(i + j)!= b.charAt(j)) break;
                if (j == 0) return true;
            }
        }
        return false;
    }
}
