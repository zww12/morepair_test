package humaneval.fixed;
import java.util.*;

// You are given 2 words. You need to return True if the second word or any of its rotations is a substring in the first word
// cycpattern_check("abcd","abd") => False
// cycpattern_check("hello","ell") => True
// cycpattern_check("whassup","psus") => False
// cycpattern_check("abab","baa") => True
// cycpattern_check("efef","eeff") => False
// cycpattern_check("himenss","simen") => True

public class CYCPATTERN_CHECK {
    public static boolean cycpattern_check(String a, String b) {
        int c;
        int d = b.length(); 
        String e = b;
        String temp;
        for (int i  = 0; i < a.length(); i += 1) {
            for (int j = 0; j < d; j += 1) {
                c = d - j - 1;
                if (c<0){
                    break;
                }
                temp = e.substring(j, j + c);
                if (a.contains(temp)) {
                    return true;
                }
            }
        }
        return false;
    }
}
