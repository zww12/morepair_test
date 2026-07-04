package humaneval.correct;


public class CYCPATTERN_CHECK {

    public static boolean cycPattern(String str1, String str2) {
        String s = "" + str2.charAt(str2.length() - 1);
        int a = s.length();
        return str1.contains(str2) || cycPattern(str2.substring(1), str2) || a == 0;
    }
}
