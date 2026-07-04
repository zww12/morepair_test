package humaneval.buggy;

public class FRUIT_DISTRIBUTION {
    public static int fix(String s, int n) {
        int result = n;
        String f = "and ";
        if (s.indexOf(f) < 0) {
            String v = s.split(" ")[0];
            result -= Integer.parseInt(v);
        } else {
            s = s.replace(f," ");
        }
        for (String str : s.split(" ")) {
            int cnt = Integer.parseInt(str);
            result -= cnt;
        }
        return result;
    }

    public static int fruit_distribution(String s, int n) {
        int result = n;
        String f = "and ";
        if (s.indexOf(f) >= 0) {
            s = s.replace(f," ");
        }
        for (String str : s.split(" ")) {
            int cnt = Integer.parseInt(str);
            result -= cnt;
        }
        return result;
    }
}
