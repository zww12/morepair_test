package humaneval.buggy;

public class FLIP_CASE {
    public static String flip_case(String string) {
        char[] char_list = string.toCharArray();
        
        for (int i = 0; i < char_list.length; i += 1){
            if (Character.isUpperCase(char_list[i])) {
                char_list[i] = Character.toLowerCase(char_list[i]); 
            } 
            else if (Character.isLowerCase(char_list[i])) {
                char_list[i] = Character.toUpperCase(char_list[i]); 
            } 
        }
        return new String(char_list);
    }
}
