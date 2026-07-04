package humaneval.buggy.v1;

import java.math.BigDecimal;
import java.math.RoundingMode;

// Write a function that takes an integer a and returns True 
// if this integer is a cube of some integer number.
// Note: you may assume the input is always valid.
// Examples:
// iscube(1) ==> True
// iscube(2) ==> False
// iscube(-1) ==> True
// iscube(64) ==> True
// iscube(0) ==> True
// iscube(180) ==> False

public class ISCUBE {
    public static boolean iscube(int a)
    {
        double root = Math.pow(a, 1. / 3);
        BigDecimal bd = BigDecimal.valueOf(root);
        int round_root = bd.setScale(0, RoundingMode.HALF_UP).intValue();

        return ((int)Math.pow(round_root, 3)) == a;
    }
}
