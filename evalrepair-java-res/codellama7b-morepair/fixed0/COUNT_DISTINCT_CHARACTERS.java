package humaneval.buggy;

import java.util.HashSet;

public class COUNT_DISTINCT_CHARACTERS {
    public static int count_distinct_characters(String string) {
        HashSet<Character> distinct = new HashSet<Character>();

        for (char c : string.toCharArray()) {
            if (! distinct.contains(Character.toLowerCase(c)))
                distinct.add(c);
        }
        return distinct.size();
    }
    
    public static void main(String[] args){
        System.out.println("" + count_distinct_characters("Java"));
        System.out.println("" + count_distinct_characters("Scala"));
        System.out.println("" + count_distinct_characters("C#"));
        System.out.println("" + count_distinct_characters("C++"));
    }
}
