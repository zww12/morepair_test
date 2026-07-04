package humaneval.buggy;

import java.util.ArrayList;

public class COUNT_NUMS {
    public static int count_nums(ArrayList<Integer> arr) {
        int count = 0;
        for(int num : arr) {
            boolean neg = num < 0;
            if(neg) {
                neg = true;
                num *= -1;
            }
            int sum = 0;
            while(num > 0) {
                sum += num % 10;
                num /= 10;
            }
            if(neg) sum *= -1;
            if(sum > 0) count++;
        }
        return count;
    }
}
