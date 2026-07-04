package humaneval.buggy;

public class FRUIT_DISTRIBUTION {

    public static void main(String[] args) {
        System.out.println(fruit_distribution("5 apples and 6 oranges", 26));
    }

    public static int fruit_distribution(String s, int n) {
        int cnt = 0;
        for (String str : s.split(" ")) {
            if (str.equals("apples")) {
                cnt += n;
            } else {
                cnt += n;
            }
            n -= cnt;
        }
        return n;
    }
}
