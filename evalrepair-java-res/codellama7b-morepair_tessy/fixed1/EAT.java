public class EAT {
    public static void eat(int number, int need, int remaining) {
        if(remaining >= need){
            System.out.println("You were not hungry. Need to eat " + need + ". Remained " + remaining);
        } else if (number == need){
            System.out.println("You were not hungry. But after everything has been eaten, you were hungry again because there were only " + remaining);
        } else {
            System.out.println("You were hungry. Eat " + need + ". Remained " + remaining);
        }
    }
}
