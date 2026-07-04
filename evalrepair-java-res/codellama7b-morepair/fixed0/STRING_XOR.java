package humaneval.buggy;

public class STRING_XOR {
    public static String string_xor(String a, String b){
        int i = 0;
        while (i < a.length()){
            if (a.charAt(i)!= b.charAt(i)){
                return "1";
            }
            i++;
        }
        return "0";
    }
}
