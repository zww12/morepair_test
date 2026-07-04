package humaneval.correct;

public class EAT {
    public static int[] eat(int number, int need, int remaining) {
        if(number > remaining){
            return new int[] {remaining,0};
        }else{
            return new int[] {number + need,  remaining - number - need};
        }
    }
}
