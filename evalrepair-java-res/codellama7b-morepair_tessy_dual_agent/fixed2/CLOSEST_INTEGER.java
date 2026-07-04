package humaneval.corrected;

// Create a function that takes a value (string) representing a number
// and returns the closest integer to it. If the number is equidistant
// from two integers, round it away from zero.

// Examples
// >>> closest_integer("10")
// 10
// >>> closest_integer("15.3")
// 15

// Note:
// Rounding away from zero means that if the given number is equidistant
// from two integers, the one you should return is the one that is the
// farthest from zero. For example closest_integer("14.5") should
// return 15 and closest_integer("-14.5") should return -15.

public class CLOSEST_INTEGER {
    public static int closest_integer(String value) {
        if (value.contains(".")) {
            while(value.endsWith("0")) {
                value = value.substring(0, value.length() - 1);
            }
            if (value.endsWith(".5")) {
                int i = Integer.parseInt(value.substring(0, value.length() - 2));
                return value.substring(0,1).equals("-")? 2*i/2 -1 : 2*i/2 +1;
            } else {
                return (int) Math.round(Double.parseDouble(value));
            }
        } else  {
            return Integer.parseInt(value);
        }
    }
}
