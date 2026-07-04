package humaneval.buggy;

/* Given length of a side and high return area for a triangle.
>>> triangle_area(5, 3)
7.5 */

public class TRIANGLE_AREA {
    public static double triangle_area(double s, double h) {
    	double area = 0;
        area = s * h / 2;
        return area;
    }
}
