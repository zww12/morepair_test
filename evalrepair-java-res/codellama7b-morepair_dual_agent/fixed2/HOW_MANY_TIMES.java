package humaneval.buggy;

public class HOW_MANY_TIMES {
    public static int how_many_times(String string, String substring) {
        int counter = 0, index = 0; 
        while(index!= -1){
            index = string.indexOf(substring, index);
            if(index == -1) {
                break;
            }
            counter += 1;
            index += substring.length();
        } 
        return counter;
    }
}
