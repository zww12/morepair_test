package humaneval.buggy;

public class DECODE_CYCLIC {
    public static String decode_cyclic(String str) {
        String s = "";
        for (int i = 0; i < str.length(); i++){
            if (str.length() >= i + 1 && str.charAt(i)!='') {
                str = str.replaceFirst(" ","");
            }
        }
        return str;
    }
}
