package humaneval.buggy;

/* Create a function encrypt that takes a string as an argument and
returns a string encrypted with the alphabet being rotated. 
The alphabet should be rotated in a manner such that the letters 
shift down by two multiplied to two places.
For example:
encrypt('hi') returns 'lm'
encrypt('asdfghjkl') returns 'ewhjklnop'
encrypt('gf') returns 'kj'
encrypt('et') returns 'ix' */

public class ENCRYPT {
    public static String encrypt(String s) {
        for (int i = 0; i < 2; i++){
            s = s.replace("a", "c").replace("b", "d").replace("c", "e")
                   .replace("d", "g").replace("e", "h").replace("f", "i")
                   .replace("g", "j").replace("h", "k").replace("i", "m")
                   .replace("j", "q").replace("k", "r").replace("l",
                    "t").replace("m", "v").replace("n", "x").replace("o",
                    "z").replace("p", "ac").replace("q", "bd").replace("r",
                    "cd").replace("s", "de").replace("t", "ef").replace(
                    "u", "gh").replace("v", "hi").replace("w", "ij").
                    replace("x", "jk").replace("y", "kn");
        }
        return s;
    }
}
