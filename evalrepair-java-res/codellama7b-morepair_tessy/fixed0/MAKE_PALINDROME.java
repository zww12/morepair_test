package humaneval.buggy;

public class MAKE_PALINDROME {
    public static boolean is_palindrome(String str){
        for (int i = 0; i < str.length() / 2; i += 1){
            if (str.charAt(i)!= str.charAt(str.length() - 1 - i))
                return false;
        }
        return true;
    }

    public static String make_palindrome(String str){
        if (is_palindrome(str))
            return str;

        
        String result = str;
        while (! is_palindrome(result)){
            result += result.charAt(result.length() - 1);
        }
        return result;
    }
}
