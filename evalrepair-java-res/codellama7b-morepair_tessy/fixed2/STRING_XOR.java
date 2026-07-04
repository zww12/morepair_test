package humaneval.buggy;

public class STRING_XOR {
    public static int string_xor(String a, String b){
        int result = 0;
        for (int i = 0; i < a.length(); i += 1){
            if (a.charAt(i)!= b.charAt(i)){
                result += 1;
            }
        }
        return result;
    }
}
