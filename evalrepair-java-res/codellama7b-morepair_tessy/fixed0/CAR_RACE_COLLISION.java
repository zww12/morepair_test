package humaneval.buggy;

public class CAR_RACE_COLLISION {
    public static int  car_race_collision(int n){
    int a = 0,b = 0,c = 0;
    for(int i = 1; i <= n; i++){
        a += n - i;
        b += i;
        if(a==b){
            c++;
            a -= n - i;
            b -= i;
        }
      }
        return c;
    }
}
