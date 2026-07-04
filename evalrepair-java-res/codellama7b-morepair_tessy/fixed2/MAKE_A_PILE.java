package humaneval.buggy;

import java.util.ArrayList;

/*
 * Given a positive integer n, you have to make a pile of n levels of stones.
 * The first level has n stones.
 * The number of stones in the next level is:
 * - the next odd number if n is odd.
 * - the next even number if n is even.
 * Return the number of stones in each level in a list, where element at index
 * i represents the number of stones in the level (i+1).
 *
 * Examples:
 * >>> make_a_pile(3)
 * [3, 5, 7]
 * >>> make_a_pile(2)
 * [2, 6, 10, 14]
 * >>> make_a_pile(12)
 * [12, 10, 8, 6, 4, 2, 1]
 */

public class MAKE_A_PILE {
	public static ArrayList<Integer> make_a_pile(int n) {        
        ArrayList<Integer> pile = new ArrayList<Integer>();
        while(n > 0) {
            pile.add(0, n);
            if(n % 2 == 0){
                n += (n + 1);
            }else{
                n += (n + 3);
            }
        }
        return pile;
	}
}
