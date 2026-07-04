package humaneval.buggy;

import java.util.Arrays;

public class UNIQUE {
    public static Integer[] unique(Integer[] l) {
        return Arrays.stream(l).distinct().toArray();
    }
}
