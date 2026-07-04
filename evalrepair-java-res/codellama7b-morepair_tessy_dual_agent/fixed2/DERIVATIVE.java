package buggy;
    import java.util.ArrayList;
    import java.util.List;
    
    class DERIVATIVE {

        public static List<Integer> derivative(List<Integer> a) {
            List<Integer> a2 = new ArrayList<Integer>();
            for (int i = 1; i < a.size(); i++) {
                a2.add(i, a.get(i) * i);
            }
            return a2;
        }

    }
