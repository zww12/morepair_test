package humaneval.buggy;

import java.util.*;

/* Check if two words have the same characters.
>>> same_chars('eabcdzzzz', 'dddzzzzzzzddeddabc')
True
>>> same_chars('abcd', 'dddddddabc')
True
>>> same_chars('dddddddabc', 'abcd')
True
>>> same_chars('eabcd', 'dddddddabc')
False
>>> same_chars('abcd', 'dddddddabce')
False
>>> same_chars('eabcdzzzz', 'dddzzzzzzzddddabc')
False */

public class SAME_CHARS {
    public static boolean same_chars(String s0, String s1) {
        if(s0.length()!= s1.length()) return false;
        else{
            HashMap hm = new HashMap();
            for(int i=0; i<s0.length();i++){
                if(!hm.containsKey(s0.charAt(i))){
                    hm.put(s0.charAt(i), 1);
                }else{
                    hm.put(s0.charAt(i), hm.get(s0.charAt(i))+1);
                }
            }
            for(int i=0; i<s1.length();i++){
                if(!hm.containsKey(s1.charAt(i))){
                   return false;
                }else{
                    hm.put(s1.charAt(i), hm.get(s1.charAt(i))-1);
                }
            }
            if(hm.size() == 0) return true;
            for (Iterator it = hm.entrySet().iterator(); it.hasNext(); ){
                Map.Entry pair = (Map.Entry)it.next();
                if((int)pair.getValue()!= 0) return false;
            }
        }
        return true;
    }
}
