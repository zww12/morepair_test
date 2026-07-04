package humaneval.buggy;

// Given a string s, count the number of uppercase vowels in even indices.

// For example:
// count_upper('aBCdEf') returns 1
// count_upper('abcdefg') returns 0
// count_upper('dBBE') returns 1

public class COUNT_UPPER {
    public static int count_upper(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i += 1) {
            char c = s.charAt(i);
            if ((i + 1) % 2 == 0) {
                if (c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U')
                    count += 1;
            }
        }
        return count;
    }
}
