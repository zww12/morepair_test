package humaneval.buggy;

/* Given a non-empty list of integers lst. add the even elements that are at odd indices..
Examples:
    add([4, 2, 6, 7]) ==> 2
    add([1, 3, 5, 7]) ==> 0
    add([2, 4, 6, 8]) ==> 12
    add([1, 3, 5, 7, 9]) ==> 25 
    
   */

public class ADD_EVEN_AT_ODD {
    public static int add_even_at_odd(int[] lst) {
        int sum = 0;
        int cnt = 0;
        for (int i = 0; i < lst.length; i += 1){
            if (lst[i] % 2 == 0) {
                cnt += 1;
                if(cnt % 2!= 0){
                    sum += lst[i];
                }
            }
            
        }
        return sum;
    }
}
