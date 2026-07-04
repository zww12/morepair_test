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
        b = b.toLowerCase();
        int l = b.length();
        String pat = "";
        for (int i = 0; i < b.length(); i += 1) {
            pat += b.charAt(b.length() - i - 1);
            if (a.toLowerCase().indexOf(pat)!= -1) return true;
        }
        return false;
    }
}
