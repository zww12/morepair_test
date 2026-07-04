package humaneval.buggy;

public class IS_PALINDROME {
    
    public static boolean isPal(String a){
        String b = new String();
        for(int i = a.length() - 1; i >= 0; i--){
            b += a.charAt(i);
        }
        if(b.equals(a)){
            return true;
        }else{
            return false;
        }
    }
}
