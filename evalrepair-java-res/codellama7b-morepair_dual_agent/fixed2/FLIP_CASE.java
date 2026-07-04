package humaneval.buggy;

public class FLIP_CASE {
    public static String flip_case(String string) {
        char[] char_list = string.toCharArray();
        
        for (int i = 0; i < char_list.length; i += 1){
            char c = char_list[i];
            if (c >= 'A' && c <= 'Z') {
                char_list[i] = (char) (c + 32);
            } 
            else if (c >= 'a' && c <= 'z') {
                char_list[i] = (char) (c - 32);
            }
        }
        return new String(char_list);
    }
}
