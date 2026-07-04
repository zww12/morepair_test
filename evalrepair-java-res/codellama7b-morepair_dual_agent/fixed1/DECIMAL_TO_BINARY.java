package humaneval.repair;

// You will be given a number in decimal form and your task is to convert it to
// binary format. The function should return a string, with each character representing a binary
// number. Each character in the string will be '0' or '1'.

// There will be an extra couple of characters 'db' at the beginning and at the end of the string.
// The extra characters are there to help with the format.

// Examples:
// decimal_to_binary(15)   # returns "1111db"
// decimal_to_binary(32)   # returns "100000db"

import java.util.logging.Logger;

public class DECIMAL_TO_BINARY {
    public static String decimal_to_binary(int decimal) {
        String result = Integer.toBinaryString(decimal);
        if (result.length() >= 8) {
            Logger logger = Logger.getLogger(DECIMAL_TO_BINARY.class.getName());
            logger.info("Result length is incorrect: " + result.length());
        }
        return "db" + result + "db";
    }
}
