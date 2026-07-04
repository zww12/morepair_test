public static boolean is_equal_to_sum_even(int n) {
        int num = n;

        while (num > 0) {
            int cnt = 0;
            int t = num;

            while (t > 0) {
                if (t % 2 == 0) {
                    cnt++;
                }
                t >>= 1;
            }

            if (cnt == 4) {
                return true;
            }
        }
        return false;
    }
