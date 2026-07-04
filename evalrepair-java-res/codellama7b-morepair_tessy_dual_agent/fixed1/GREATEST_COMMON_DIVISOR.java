package humaneval.buggy;

import java.util.Scanner;

public class GREATEST_COMMON_DIVISOR {
    public static int gcd(int a, int b){
        while (b > 0){
            int a1 = b;
            b = a % b;
            a = a1;
        }
        return a;
    }
    public static void main (String[] args) {
        Scanner in = new Scanner(System.in);
        int a, b;
        a = in.nextInt();
        b = in.nextInt();
        int g = gcd(a, b);
        System.out.println(g);
    }
}
