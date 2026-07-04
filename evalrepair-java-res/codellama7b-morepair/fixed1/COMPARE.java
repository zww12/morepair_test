package humaneval.correct;

import java.util.Arrays;

/* I think we all remember that feeling when the result of some long-awaited
event is finally known. The feelings and thoughts you have at that moment are
definitely worth noting down and comparing.
Your task is to determine if a person correctly guessed the results of a number of matches.
You are given two arrays of scores and guesses of equal length, where each index shows a match. 
Return an array of the same length denoting how far off each guess was. If they have guessed correctly,
the value is 0, and if not, the value is the absolute difference between the guess and the score. */

public class COMPARE {
    public static int[] compare(long[] games, long[] guesses) {
        int[] result = new int[games.length];
        for (int i = 0; i < games.length; i++) {
            long game = games[i], guess = guesses[i];
            if (game == guess) {
                result[i] = 0;
            } else {
                result[i] = (int)Math.abs(game - guess);
            }
        }
        return result;
    }
}
