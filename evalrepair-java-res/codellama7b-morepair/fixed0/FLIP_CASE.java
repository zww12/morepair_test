package humaneval.buggy;


public class FLIP_CASE {
    public static String flip_case(String string) {
        char[] char_list = string.toCharArray();
        
        if (string == "" || string.length() == 0) {
            return string;
        }
        for (int i = 0; i < char_list.length; i += 1){
            char c = char_list[i];
            if (Character.isUpperCase(c)) {
                char_list[i] = Character.toLowerCase(c); 
            } 
            else { 
                char_list[i] = Character.toUpperCase(c); 
            } 
        }
        return new String(char_list);
    }
}
