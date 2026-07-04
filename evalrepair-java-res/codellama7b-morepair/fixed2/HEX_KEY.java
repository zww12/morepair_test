public class HEX_KEY {
    public static String hex_key(String num) {
        int s = 0;
        for (char c : num.toCharArray()) {
            if (c == '2' || c == '3' || c == '5' || c == '7')
                s += 1;
        }
        return Integer.toString(s);
    }
}
