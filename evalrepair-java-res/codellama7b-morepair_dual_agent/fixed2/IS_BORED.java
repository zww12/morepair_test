package humaneval.fix;

public class IS_BORED {
    public static int is_bored(String S) {
        String[] sentences = S.split("[.?!]");
        int result = 0;
        for (String sentence : sentences) {
            if (sentence.length() >= 2 && sentence.substring(0, 2).equals("I "))
                result += 1;
        }
        return result;
    }
}
