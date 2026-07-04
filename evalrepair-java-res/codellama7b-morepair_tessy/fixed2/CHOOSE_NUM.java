package humaneval.buggy;

/*
    This function takes two positive numbers x and y and returns the
    biggest even number that is in the range [x, y] inclusive. If 
    there's no such number, then the function should return -1.

    For example:
    choose_num(12, 15) = 14
    choose_num(13, 12) = -1
*/

public class CHOOSE_NUM {
    public static int choose_num(int x, int y) {
        if(x > y) return -1;
        int a = x; 
        while(a <= y){
            if((a % 2) == 0) return a;
            a++;
        }
        return -1;
    }
}
