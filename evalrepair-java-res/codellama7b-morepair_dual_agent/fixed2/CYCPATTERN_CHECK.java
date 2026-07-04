package humaneval.buggy;

// You are given 2 words. You need to return True if the second word or any of its rotations is a substring in the first word
// The rotation means that all the characters in the second word are moved one position backwards in the alphabet (i.e. 'a' becomes 'b', 'b' becomes 'c', etc.).
// After the first word is rotated, you need to check if any rotated version of the second word is a substring of it.
// cycpattern_check("abcd","abd") => False
// cycpattern_check("hello","ell") => True
// cycpattern_check("whassup","psus") => False
// cycpattern_check("abab","baa") => True
// cycpattern_check("efef","eeff") => False
// cycpattern_check("himenss","simen") => True

public class CYCPATTERN_CHECK {
    public static boolean cycpattern_check(String a, String b) {
        int l = b.length();
  String tmp;
        String pat = b;
        for (int i = 0; i < a.length(); i += 1) {
            for (int j = 0; j < l; j += 1) {
                if (a.substring(i, i + l).equals(pat.substring(j, j + l))) return true;
    tmp = pat.substring(0, j) + pat.substring(j + 1, l);
    pat = tmp;
            }
        }
        return false;
    }
}
