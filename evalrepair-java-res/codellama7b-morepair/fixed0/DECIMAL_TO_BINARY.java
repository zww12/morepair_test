package fixed;

public class DecimalToBinary {
    public static String decimalToBinary(int decimal) {
        String result = Integer.toBinaryString(decimal);
        // Add leading '0' to the result string if the length of the string is less than 8
        if (result.length() < 8) {
            result = "0".concat(result);
        }
        return "db".concat(result).concat("db");
    }
}
