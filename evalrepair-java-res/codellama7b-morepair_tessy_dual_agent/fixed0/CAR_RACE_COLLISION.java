package humaneval.buggy;

/* Imagine a road that's a perfectly straight infinitely long line.
   n cars are driving left to right;  simultaneously, a different set of n cars
   are driving right to left.   The two sets of cars start out being very far
   from each other.  All cars move in the same speed.  Two cars are said to collide
   when a car that's moving left to right hits a car that's moving right to left.
   However, the cars are infinitely sturdy and strong; as a result, they continue
   moving in their trajectory as if they did not collide.

   This function outputs the number of such collisions. */

import java.util.ArrayList;
import java.util.List;

public class CAR_RACE_COLLISION {

    public static int car_race_collision(int n) {
        boolean[] l2r=new boolean[n+128];//initially,none are on the road
        boolean[] r2l=new boolean[n+128];//initially,none are on the road
        for(int i=0;i<=n;i++){
            l2r[i]=true;
            r2l[n-i]=true;//except for one car each from the two sets that are on the road
        }
        int sum=0;
        List<Integer> b=new ArrayList<>();//keep track of positions where collisions occur
        int x1,x2;
        for(int i=0;i<=n;i++){
            x1=i;
            x2=n-i;
            while(l2r[x1]||r2l[x2]){//if one or both are out of the road, they won't collide
                if(i%6==0){//the cars move every 6th unit
                    if(l2r[x1]&&r2l[x2]){//if both are still on the road and close enough to collide
                        l2r[x1]=false;
                        r2l[x2]=false;
                        b.add(x1);
                    }
                }
                else if(l2r[x1]&&x2>=n-6){//if one is too close to the end of the road to possibly collide
                    l2r[x1]=false;
                }
                else if(r2l[x2]&&x1<=6){//if one is too close to the end of the road to possibly collide
                    r2l[x2]=false;
                }
                else{//otherwise, move one unit towards the other set
                    if(x1<x2){
                        x1++;
                    }
                    else{
                        x2--;
                    }
                }
            }
        }
        for(int i=0;i<b.size();i++){
            sum+=(b.get(i)-i)*2;
        }
        return sum;
    }
}
