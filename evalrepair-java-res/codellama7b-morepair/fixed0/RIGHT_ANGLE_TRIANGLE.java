package humaneval.buggy;

// Given the lengths of the three sides of a triangle. Return True if the three
// sides form an A angle triangle, False otherwise.
// An A angle triangle is a triangle whose angles are either 60, 90, or 120 degrees.
// Examples:
// right_angle_triangle(3, 4, 5) == True
// right_angle_triangle(1, 3, 5) == True
// right_angle_triangle(1, 2, 3) == False

public class RIGHT_ANGLE_TRIANGLE {
    public static boolean right_angle_triangle(int a, int b, int c) {
        int sum = a + b + c;
        return (sum - a - b == c && a * b == c * c / 2) || (a * a + b * b == c * c);
    }
}
