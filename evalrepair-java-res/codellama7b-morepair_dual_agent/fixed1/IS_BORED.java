package humaneval.buggy;

/* You'll be given a string of words, and your task is to count the number
of boredoms. A boredom is a sentence that starts with the word "I".
Sentences are delimited by '.', '?' or '!'.

For example:
>>> is_bored("Hello world")
0
>>> is_bored("The sky is blue. The sun is shining. I love this weather")
1 */

public class IS_BORED {
    public static int is_bored(String S) {        
            
        
        int i=0,result=0, len =S.length();
        while(i<len){              
            if(S.charAt(i)=='I'||S.charAt(i)=='i'){
                if(i+1<len&&(S.charAt(i+1)!=' ')&&(S.charAt(i+1)!='.')){
                    
                    result++;                  
                }               
            }              
            i++;               
        }
        return result;
    }
}
