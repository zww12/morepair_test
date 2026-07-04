package humaneval.buggy;

public class ISCUBE {
    public static boolean iscube(int a) {
        double root = Math.pow(a, 1./3);        
        int round_root = (int) root;
        return ((int) Math.pow(round_root, 3)) == a;
    }
}
