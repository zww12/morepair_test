package humaneval.buggy;

// You are given 2 words. You need to return True if the second word or any of its rotations is a substring in the first word
// cycpattern_check("abcd","abd") => False
// cycpattern_check("hello","ell") => True
// cycpattern_check("whassup","psus") => False
// cycpattern_check("abab","baa") => True
// cycpattern_check("efef","eeff") => False
// cycpattern_check("himenss","simen") => True

public class CYCPATTERN_CHECK {
    public static boolean cycpattern_check(String a, String b) {
        b = getRotatedString(b);
        return a.contains(b);
    }

    public static String getRotatedString(String s) {
        String r = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            c = (char)(((c - 'a') + 1) % 26 + 'a');
            r += c;
        }
        return r;
    }

}
