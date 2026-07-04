package humaneval.buggy;

import java.util.ArrayList;

public class GET_ROW {
    public class Tuple{
        int x;
        int y;
        public Tuple(int x, int y) {
            this.x = x;
            this.y = y;            
        }
        @Override
        public boolean equals(Object o) {
            if (o instanceof Tuple) {
                Tuple to = (Tuple) o;
                return this.x == to.x && this.y == to.y;
            }
            return false;
        }
        @Override
        public int hashCode(){
            return x * 31 + y;
        }
    } 

    public static ArrayList<GET_ROW.Tuple> get_row(ArrayList<ArrayList<Integer>> lst, int v) {
        ArrayList<Tuple> result = new ArrayList<Tuple>();

        for (int i = 0; i < lst.size(); i += 1) {
            for (int j = lst.get(0).size() - 1; j >= 0; j -= 1) {
                if (lst.get(i).get(j) == v){
                    result.add(new GET_ROW().new Tuple(i, j));
                }
            }
        }
        return new ArrayList<>(new java.util.HashSet<>(result));
    }
}
