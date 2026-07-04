package humaneval.corrected;

/*
    This function takes two positive numbers x and y and returns the
    biggest even number that is in the range [x, y] inclusive. If there's
    no such number, then the function should return -1.

    For example:
    choose_num(12, 15) = 14
    choose_num(13, 12) = -1
*/

public class CHOOSE_NUM {
    public static int choose_num(int x, int y) {
        int mid = 0;
        while(x <= y){
            mid = x + (y - x) / 2;
            if((mid % 2) == 0 && mid <= y){
                if(mid == y) return mid;
                else if( y - mid <= mid - x) return mid;
                else x = mid + 1;
            }
            else y = mid - 1;
        }  
        return -1;
    }
}
