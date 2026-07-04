package humaneval.buggy;

public class FizzBuzz{
    public static int fizzBuzz(int n){
        int result = 0;
        for (int i = 0; i < n; i += 1){
            int j = i;
            if ((j % 15 == 0 || j % 5 == 0 || j % 7 == 0 || j % 3 == 0) && (j + "".substring(j, j + 1)!= "7")) {
                result += 1;
            }
        }
        return result;
    }
}
