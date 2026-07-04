package humaneval.buggy;

import java.math.BigDecimal;
import java.math.RoundingMode;

// Write a function that takes an integer a and returns True 
// if this ingeger is a cube of some integer number.
// Note: you may assume the input is always valid.
// Examples:
// iscube(1) ==> True
// iscube(2) ==> False
// iscube(-1) ==> True
// iscube(64) ==> True
// iscube(0) ==> True
// iscube(180) ==> False

public class ISCUBE {
    public static boolean iscube(int a) {
        int max = (int)Math.pow(a, 1./2);
        for (int i = 0; i < max; i++) {
            if ((int)Math.pow(i, 3) == a) {
                return true;
            }
        }
        return false;
    }
}
