package humaneval.buggy;

import java.util.BitSet;

public class STRING_XOR {
    public static String string_xor(String a, String b){
        BitSet bs1 = stringToBitSet(a);
        BitSet bs2 = stringToBitSet(b);
        bs1.xor(bs2);
        return bitSetToString(bs1);
    }

    private static BitSet stringToBitSet(String s) {
        s = s.length() % 8 == 0? s : s.substring(0, s.length() - s.length() % 8) + "00000000";
        int len = s.length() / 8;
        BitSet bs = new BitSet(len);
        for (int i = 0; i < len; i++)
            bs.set(i, Integer.parseInt(s.substring(8 * i, 8 * (i + 1)), 2));
        return bs;
    }

    private static String bitSetToString(BitSet bs){
        StringBuilder sb = new StringBuilder();
        for (int i = bs.nextSetBit(0); i >= 0; i = bs.nextSetBit(i + 1)){
            sb.append(i);
        }
        return sb.toString().substring(0, sb.toString().length() - 1).replaceAll(".{8}", "$0 ");
    }
}
