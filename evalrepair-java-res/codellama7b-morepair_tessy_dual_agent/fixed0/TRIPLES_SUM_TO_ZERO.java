package humaneval.buggy;

/* 
triples_sum_to_zero takes a list of integers as an input.
it returns True if there are three distinct elements in the list that
sum to zero, and False otherwise.

>>> triples_sum_to_zero([1, 3, 5, 0])
True
>>> triples_sum_to_zero([1, 3, -2, 1])
True
>>> triples_sum_to_zero([1, 2, 3, 7])
False
>>> triples_sum_to_zero([2, 4, -5, 3, 9, 7])
True
>>> triples_sum_to_zero([1])
False
*/

public class TRIPLES_SUM_TO_ZERO {
	public static boolean triples_sum_to_zero(int[] numbers) {
        
        java.util.Set<Integer> set = new java.util.HashSet<>(); // set is used to find duplications quickly by using "contains" method
        
        for (int i = 0; i < numbers.length; i++) { // iterating 3 times
            
            for (int j = i + 1; j < numbers.length; j++) { // iterating 2 times
                
                for (int k = j + 1; k < numbers.length; k++) { // iterating 1 time
                    
                    if (set.contains(numbers[j]) || set.contains(numbers[k])) // checking for duplications
                        continue; // if numbers[j] and numbers[k] are already in the set, we will skip this particular combination
                    
                    if (numbers[i] + numbers[j] + numbers[k] == 0) { // checking if the sum is zero
                        return true; // if they sum to zero, and none are duplicates, return True
                    }
                    
                    set.add(numbers[j]); // adding numbers[j] to the set to prevent duplicates
                    set.add(numbers[k]); // adding numbers[k] to the set to prevent duplicates
                }
            }
        }
        return false; // if all the combinations are checked and none of them found to sum to zero, return False
    }
}
