package humaneval.buggy;

public class FIB {
    public static void main(String[] args) {
        System.out.println(fib(10));
        System.out.println(fib(1));
        System.out.println(fib(8));
    }
    
    public static int fib(int n) {
        if (n < 2) {
            return n;
        }else {
            return fib(n - 1) + fib(n - 2);
        }
    }
}
