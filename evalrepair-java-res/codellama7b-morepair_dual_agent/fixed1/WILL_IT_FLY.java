package humaneval.fix;
import humaneval.buggy.WILL_IT_FLY;
import java.util.Arrays;

/* Write a function that returns True if the object q will fly, and False otherwise.
The object q will fly if it's balanced (it is a palindromic list) and the sum of its elements is less than or equal the maximum possible weight w.

Example:
will_it_fly([1, 2], 5) ➞ False 
# 1+2 is less than the maximum possible weight, but it's unbalanced.

will_it_fly([3, 2, 3], 1) ➞ False
# it's balanced, but 3+2+3 is more than the maximum possible weight.

will_it_fly([3, 2, 3], 9) ➞ True
# 3+2+3 is less than the maximum possible weight, and it's balanced.

will_it_fly([3], 5) ➞ True
# 3 is less than the maximum possible weight, and it's balanced. */

public class will_it_fly extends WILL_IT_FLY{
    
    private int[] q,w;
    
    public will_it_fly(int[] q, int w)
    {
        this.q = q;
        this.w = new int[q.length*2];
        for (int i = 0; i < q.length; i++)
            this.w[i] = q[i];
        this.w[this.w.length - 1] = q[q.length - 1];
        Arrays.sort(this.w);
        System.out.println(Arrays.toString(this.w));
        
    }
    public boolean balance()
    {
        return Arrays.equals(this.q, Arrays.copyOfRange(this.w, 0, this.q.length)) && this.sum() <= this.w[this.q.length];
    }
    public int sum()
    {
        int sum = 0;
        for (int i = 0; i < q.length; i++)
            sum += q[i];
        return sum;    
    }
}
