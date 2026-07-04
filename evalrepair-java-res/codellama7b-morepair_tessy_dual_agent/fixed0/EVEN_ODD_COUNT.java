package humaneval.corrected;

// Given an integer. return a tuple that has the number of even and odd digits respectively.

//     Example:
//     even_odd_count(123) ==> (0, 3)
//     even_odd_count(12)  ==> (1, 1)
//     even_odd_count(1)   ==> (0, 1)

public class EVEN_ODD_COUNT {
    public static int[] even_odd_count(int num) {
        if (num == 0) return new int[]{0, 0};
        int even_count = 0, odd_count = 0;
        for (char c : (num + "").toCharArray()) {
            int tmp = 0;
            tmp = Character.getNumericValue(c);
            if (tmp % 2 == 0) {
                even_count++;
            } else if (tmp % 2 == 1) {
                odd_count++;
            }
        }
        return new int[]{even_count, odd_count};
    }
}
