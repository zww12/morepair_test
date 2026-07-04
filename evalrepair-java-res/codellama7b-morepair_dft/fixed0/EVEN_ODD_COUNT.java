package humaneval.buggy;

// Given an integer. return a tuple that has the number of even and odd digits respectively.

//     Example:
//     even_odd_count(-12) ==> (1, 1)
//     even_odd_count(123) ==> (1, 2)

public class EVEN_ODD_COUNT {
    public static int[] even_odd_count(int num) {
        int even_count = 0;
        int odd_count = 0;

        for (char c : (num + "").toCharArray()) {
            if (c == '0' || c == '2' || c == '4' || c == '6' || c == '8') even_count += 1;
            if (c == '1' || c == '3' || c == '5' || c == '7' || c == '9') odd_count += 1;
        }
        return new int[] {even_count, odd_count};
    }
}
