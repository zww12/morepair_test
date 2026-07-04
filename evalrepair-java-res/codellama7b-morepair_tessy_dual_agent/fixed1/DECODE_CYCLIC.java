package humaneval.buggy;

import java.util.ArrayList;

public class DECODE_CYCLIC {
    public static String decode_cyclic(String s){
        class Cipher {
            String encode (String a){
                ArrayList<String> parts = new ArrayList<String>();
                for(int i = 0; i < a.length(); i += 3){
                    parts.add(a.substring(i, Math.min(a.length(), i + 3)));
                }

                String tmp, out = "";
                for (int i = parts.size() - 1; i >= 0; i--){
                    tmp = parts.get(i);
                    out += tmp.substring(1, 2) + tmp.substring(0, 1);
                }

                return out;
            }
        }

        final Cipher cipher = new Cipher();
        return cipher.encode(cipher.encode(s));
    }
}
