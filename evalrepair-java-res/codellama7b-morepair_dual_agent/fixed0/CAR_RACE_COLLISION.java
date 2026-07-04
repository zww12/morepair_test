package humaneval.buggy;

import java.util.HashSet;
import java.util.Set;

/* Imagine a road that's a perfectly straight infinitely long line.
  n cars are driving in two directions;  simultaneously, a different set of n cars
  are driving in the other direction.   The two sets of cars start out being very far from
  each other.  All cars move in the same speed.  Two cars are said to collide
  when a car that's moving in one direction hits a car that's moving in the opposite direction.
  However, the cars are infinitely sturdy and strong; as a result, they continue moving
  in their trajectory as if they did not collide.

  This function outputs the number of such collisions. */

public class CAR_1D_RACE_COLLISION {
    public static int car_race_collision_1d(int n) {
        Set<Integer> set = new HashSet<>();
        for(int i = 1; i <= n; i++)
            set.add(i);
        int sum  = 0;
        while(!set.isEmpty()) {
            int temp = set.iterator().next();
            set.remove(temp);
            sum++;
            if(sum % 2!= 0) {
                set.add(temp);
            }
        }
        return n;
    }
}
