public class ISCUBE {
    public static boolean isCube(int a) {
        double root = Math.pow(a, 1./3);
        BigDecimal bd = BigDecimal.valueOf(root);
        int round_root = bd.setScale(0, RoundingMode.HALF_UP).intValue();

        return ((int) Math.pow(round_root, 3)) == a;
    }
}
