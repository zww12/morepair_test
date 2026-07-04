package humaneval.buggy;

// Write a function that takes a message, and encodes in such a 
// way that it swaps case of all letters, replaces all vowels in 
// the message with the letter that appears 2 places ahead of that 
// vowel in the english alphabet. 
// Assume only letters. 

// Examples:
// >>> encode('test')
// 'TGST'
// >>> encode('This is a message')
// 'tHKS KS C MGSSCGG'

public class ENCODE {
    public static String encode(String message) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < message.length(); i++) {
            char c = message.charAt(i);
            if (Character.isUpperCase(c)) {
                c = (char) (c - 65 + 2) % 26 + 65;
            } else {
                c = (char) (c - 97 + 2) % 26 + 97;
            }
            sb.append(c);
        }
        return sb.toString();
    }
}
