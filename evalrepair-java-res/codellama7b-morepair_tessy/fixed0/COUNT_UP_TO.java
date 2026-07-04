package humaneval.buggy;

import java.util.ArrayList;
import java.util.List;

public class COUNT_UP_TO {
    public static List<Integer> count_up_to(int n) {
        if (n <= 1) return new ArrayList<>();
        boolean[] primes = new boolean[n];
        for (int i = 0; i < n; i++) {
            primes[i] = true;
        }
        for (int i = 2; i * i < n; i++) {
            if (primes[i]) {
                for (int j = i * i; j < n; j += i) {
                    primes[j] = false;
                }
            }
        }
        List<Integer> answer = new ArrayList<>();
        for (int i = 2; i < n; i++) {
            if (primes[i]) answer.add(i);
        }
        return answer;
    }
}
