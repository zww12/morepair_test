package humaneval.buggy;

class MATCH_PARENS {
    public static String match_parens(String[] lst) {
        String c="No";
        String s = lst[0] + lst[1];
        if(s.indexOf(')') == -1) {
            return c;
        } else {
            return "Yes";
        }
    }
}
