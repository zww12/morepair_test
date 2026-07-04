package humaneval.buggy;

public class DECIMAL_TO_BINARY {
    public static String decimal_to_binary(int decimal) {
        String result = "";
        while (decimal > 0) {
            result = (decimal % 2 == 0? "0" : "1") + result;
            decimal /= 2;
        }
        return "db" + result + "db";
    }
}
