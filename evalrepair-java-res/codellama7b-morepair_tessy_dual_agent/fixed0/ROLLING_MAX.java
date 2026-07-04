package humaneval.buggy;

import java.util.Scanner;

public class GREATEST_COMMON_FACTOR {
    public static int gcf(int a, int b) {
        if (a > b) {
            return gcf(a - b, b);
        } else if (a < b) {
            return gcf(a, b - a);
        } else {
            return a;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(gcf(a, b));
    }
}
