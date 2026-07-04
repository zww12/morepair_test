public class COUNT_UPPER {
    public static void main(String[] args) {
        System.out.println(count_upper("ABCDEFG"));
        System.out.println(count_upper("aBCdEf"));
        System.out.println(count_upper("abcdefg"));
        System.out.println(count_upper("dBBE"));
    }

    public static int count_upper(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i += 2) {
            char c = s.charAt(i);
            if (c >= 'A' && c <= 'Z')
                count += 1;
        }
        return count;
    }
}
