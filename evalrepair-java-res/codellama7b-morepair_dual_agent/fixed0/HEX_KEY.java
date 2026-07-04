package solution;

// You have been given a task to write a function that takes a string
// representing a hexadecimal number and counts the number of
// hexadecimal digits that are prime. Hexadecimal digits are 0-9,
// A-F, and prime numbers are 2, 3, 5, 7, 11, 13, 17, and beyond.
// This means that if the number is less than 11, it's not prime,
// and the count should not be incremented. After that, you need
// to determine the decimal value of each hexadecimal digit and
// check if it's prime. If it is, increment the count.
// Note: You should not convert the hexadecimal number to a decimal
// number at any point during the process. You only need to perform
// character checks and convert the hexadecimal string to an integer
// for comparison.

import java.math.BigInteger;

public class HexKey {

    public static int countPrimes(String hexNumber) {

        int count = 0;

        // Iterate through each character in the string
        for (int i = 0; i < hexNumber.length(); i++) {        
            // Check if the character is a hexadecimal digit
            if (Character.isDigit(hexNumber.charAt(i)) || hexNumber.charAt(i) >= 'A' && hexNumber.charAt(i) <= 'F') {
                
                // Convert the hexadecimal character to an integer
                int currentDigit = (int) hexNumber.charAt(i);

                // If the digit is smaller than 11, it's not prime
                if (currentDigit <= 10) {
                    continue;
                }

                // Determine if the current digit is prime
                if (isPrime(currentDigit)) {
                    count++;
                }
            }
        }

        return count;
    }

    // Helper function to check if a number is prime
    public static boolean isPrime(int number) {
        // Check if the number is divisible by 2, 3, or 5
        for (int divisor = 2; divisor * divisor <= number; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }

        // If the number is not divisible by 2, 3, or 5, it's prime
        return true;
    }
}
