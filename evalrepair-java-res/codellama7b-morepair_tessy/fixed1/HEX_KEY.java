package humaneval.fixed;

import java.util.ArrayList;

public class HEX_KEY {
    public static int hex_key(String num) {
        ArrayList<Character> nums = new ArrayList<>();
        for (char c : num.toUpperCase().toCharArray()) {
            if (c >= '0' && c <= '9') {
                int tmp = c - '0';
                if (isPrime(tmp)) {
                    nums.add(c);
                }
            } else if (c >= 'A' && c <= 'F') {
                int tmp = c - 'A' + 10;
                if (isPrime(tmp)) {
                    nums.add(c);
                }
            }
        }
        return nums.size();
    }

    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
