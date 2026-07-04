package humaneval.buggy;

/* You'll be given a string of words, and your task is to count the number
of boredoms. A boredom is a sentence that starts with the word "I".
Sentences are delimited by '.', '?' or '!'.

For example:

S = "Hello world"
Result = 0

S = "The sky is blue. The sun is shining. I love this weather"
Result = 1
*/

public class IS_BORED {
    public static int isBored(String s) {
        int count = 0;
        String[] sentences = s.split("\\s+");
        for (String sentence : sentences) {
            if (sentence.length() >= 2 && sentence.startsWith("I "))
                count++;
        }
        return count;
    }
}
