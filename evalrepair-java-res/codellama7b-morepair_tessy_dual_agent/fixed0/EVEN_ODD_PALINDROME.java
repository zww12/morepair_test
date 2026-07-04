package humaneval.correct;

import java.util.ArrayList;
import java.util.Arrays;

public class EVEN_ODD_PALINDROME {
    public static boolean isPalindrome(int n) {
        String str = Integer.toString(n);
        for (int i = 0; i < str.length() / 2; i++) {
            if (str.charAt(i)!= str.charAt(str.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }

    public static ArrayList<Integer> getEvenOddCount(int n) {
        int evenCount = 0, oddCount = 0;
        for (int i = 1; i <= n; i++) {
            if (isPalindrome(i)) {
                if ((i & 1) == 0) {
                    evenCount++;
                } else {
                    oddCount++;
                }
            }
        }
        ArrayList<Integer> result = new ArrayList<>(Arrays.asList(evenCount, oddCount));
        return result;
    }
}
