package humaneval.buggy;

// You are given a string s. If s[i] is a letter, reverse its case from lower to upper or vice versa, otherwise keep it as it is. If the string contains no letters, reverse the string. The function should return the realized string.
// Examples
// solve("ab") = "Ab"
// solve("a1b") = "A1b"
// solve("app") = "Pp"
// solve("#a@C") = "#A@c"
// Correct only the specified function in the SOLVE_STRING.java file without changing the package name or the name of the SOLVE_STRING class.
//
// This is an incorrect code (Solve_String.java). Can you repair it?

public class SOLVE_STRING {
    public static String solve(String str) {
        boolean hasLetter = false;
        for (char s : str.toCharArray()) {
            if (Character.isLetter(s)) {
                hasLetter = true;
                break;
            }
        }
        if (!hasLetter) {
            StringBuilder sb = new StringBuilder();
            for (int i = str.length() - 1; i >= 0; i--) {
                sb.append(str.charAt(i));
            }
            return sb.toString();
        }
        StringBuilder sb = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (Character.isLowerCase(c)) {
                sb.append(Character.toUpperCase(c));
            } else if (Character.isUpperCase(c)) {
                sb.append(Character.toLowerCase(c));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
