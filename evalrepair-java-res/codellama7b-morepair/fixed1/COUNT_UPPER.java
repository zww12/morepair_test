package humaneval.buggy;

// Given a string s, count the number of uppercase vowels in even indices.

// For example:
// count_upper('aBCdEf') returns 1
// count_upper('abcdefg') returns 0
// count_upper('dBBE') returns 1

public class COUNT_UPPER {
    public static int count_upper(String s) {
        int count = 0;
        if (s.length() <= 0) {
            return count;
        }
        for (int i = 0; i < s.length(); i += 2) {
            char c = s.charAt(i);
            if (c!= 'a' && c!= 'e' && c!= 'i' && c!= 'o' && c!= 'u') {
                continue;
            }
            count += 1;
        }
        return count;
    }
}
