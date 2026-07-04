package humaneval.buggy;

public class STRING_XOR {
    public static String string_xor(String a, String b){
        String result = "";
        for (int i = 0; i < a.length(); i++){
            if (a.charAt(i)!= b.charAt(i)){
                result += "1";
            } else {
               result += "0"; 
            }
        }
        return result;
    }
}
