package humaneval.buggy;

// Complete the function that takes two integers and returns 
// the product of their unit digits.
// Assume the input is always valid.
// Examples:
// multiply(148, 412) should return 16.
// multiply(19, 28) should return 72.
// multiply(2020, 1851) should return 3.
// multiply(14,-15) should return 20.

public class MULTIPLY {
    public static int multiply(int a, int b) {
        int d = a / 10, s = b / 10;
        int v = a % 10, k = b % 10;
        return d * s + v * k;
    }
}
