package humaneval.buggy;

// Complete the function that takes two integers and returns 
// the product of their unit digits.
// Assume the input is always valid.
// Examples:
// multiply(148, 412) should return 16.
// multiply(19, 28) should return 72.
// multiply(2020, 1851) should return 2.
// multiply(14,-15) should return -20.

public class MULTIPLY {

    public static int multiply(int a, int b) {
        int sum = 0;
        int p = a;
        int q = b;

        while(p>0){
            sum += p%10 * q%10;
            p/=10;
        }
        return sum;
    }
}
