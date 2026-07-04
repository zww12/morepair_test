package humaneval.repair;

import humaneval.CLOSEST_INTEGER_TEST;

// Create a function that takes a value (string) representing a number
// and returns the closest integer to it. If the number is equidistant
// from two integers, round it away from zero.

// Tester class:
// Examples
// >>> closest_integer("10")
// 10
// >>> closest_integer("15.3")
// 15

// Note:
// Rounding away from zero means that if the given number is equidistant
// from two integers, the one you should return is the
// one that is the farthest from zero. For example closest_integer("14.5") should
// return 15 and closest_integer("-14.5") should return -15.

public class CLOSEST_INTEGER {
    public static int closest_integer(String value) throws Exception {
        if (value.indexOf('.') >= 0) {
            while (value.charAt(value.length() - 1) == '0')
                value = value.substring(0, value.length() - 1);
        }

        double num = Double.parseDouble(value);
        int result = 0;
        if (value.substring(value.length() - 2).equals(".5")) {
            if (num >= 0) {
                result = (int)Math.floor(num);
            } else {
                result = (int)Math.ceil(num);
            }
        } else if (value.equals("0.5")) {
            result = 1;
        } else {
            result = (int)Math.round(num);
        }

        return result;
    }
}
