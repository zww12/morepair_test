package humaneval.buggy;

/*
This code contains a logical error in the add function.
The problem is that the operator '|' is used instead of the '+' operator
to concatenate the numbers. To fix the code, replace the '|' with a '+'
operator.

In this case, the add function is supposed to add two integers together,
but because of the incorrect operator, the result will be the bitwise OR
of the two numbers. To fix this, replace '|' with '+' in the
add function's implementation.

After making this change, the add function will correctly add two
integers and return their sum.
*/

public class ADD {
    public static int add(int x, int y) {
        return x + y;
    }
}
