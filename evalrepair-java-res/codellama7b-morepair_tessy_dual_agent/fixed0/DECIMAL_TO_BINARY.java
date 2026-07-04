package humaneval.buggy;

import java.util.ArrayList;

public class DECIMAL_TO_BINARY {
    public static String decimal_to_binary(int decimal) {

        ArrayList<Character> binaryArray=new ArrayList<>();

        while (decimal!= 0){
            int remainder = decimal % 2;
            binaryArray.add(remainder == 0? '0' : '1');
            decimal /= 2;
        }
        for (int i = binaryArray.size() - 1; i >= 0; i--) {
            System.out.print(binaryArray.get(i));
        }
        return "db" + result + "db";
    }
}
