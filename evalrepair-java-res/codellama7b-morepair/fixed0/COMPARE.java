package humaneval.buggy;

/* I think we all remember that feeling when the result of some long-awaited
event is finally known. The feelings and thoughts you have at that moment are
definitely worth noting down and comparing.
Your task is to determine if a person could have guessed the results of a number of matches.
You are given two arrays of scores and guesses of equal length, where each index shows a match. 
Return an array of the same length denoting if each guess was correct or not. If a guess is equal to a score, then it is correct. If not, then the answer is the absolute difference between the guess and the score. */


import java.util.Arrays;

public class COMPARE {
    public static int[] compare(int[] game, int[] guess) {
        if (game.length!= guess.length) {
            throw new RuntimeException("The arrays must be of the same length");
        }
        int[] result = new int[game.length];

        for (int i = 0; i < game.length; i += 1) {

            if (game[i] == guess[i]) {
       
                result[i] = 0;

            } else {
                
                result[i] = Math.abs(game[i] - guess[i]);
            }
        }

        return result;
    }
}
