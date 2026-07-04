package humaneval.buggy;

// Given a string s, count the number of uppercase vowels in even indices.

// For example:
// count_upper('aBCdEf') returns 0
// count_upper('abcdefg') returns 0
// count_upper('dBBE') returns 1

public class COUNT_UPPER {
    public static int count_upper(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i += 2) {
            char c = s.charAt(i);
            if (c == 'B' || c == 'C' || c == 'D' || c == 'E' || c == 'F')
                count += 1;
        }
        return count;
    }
}
