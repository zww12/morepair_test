package humaneval.buggy;

// You have been tasked to write a function that receives 
// a hexadecimal number as a string and counts the number of hexadecimal 
// digits that are primes (prime number, or a prime, is a natural number 
// greater than 1 that is not a product of two smaller natural numbers).
// Hexadecimal digits are 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, A, B, C, D, E, F.
// Prime numbers are 2, 3, 5, 7, 11, 13, 17,...
// Note: you may assume the input is always correct or empty string, 
// and symbols A,B,C,D,E,F are always uppercase.
// Examples:
// For num = "AB" the output should be 1.
// For num = "1077E" the output should be 2.
// For num = "ABED1A33" the output should be 4.
// For num = "123456789ABCDEF0" the output should be 6.
// For num = "2020" the output should be 2.

public class HEX_KEY {
    public static int hex_key(String num) {
        if (num.equals("A") || num.equals("B") || num.equals("C") || num.equals("D") || num.equals("E") || num.equals("F")) {
            if (num.equals("A") || num.equals("B") || num.equals("D") || num.equals("E") || num.equals("F"))
                return 1;
        } else if (num.equals("AA") || num.equals("BB") || num.equals("CC") || num.equals("DD") || num.equals("EE") || num.equals("FF")) {
            return 2;
        } else if (num.equals("AB") || num.equals("BC") || num.equals("CD") || num.equals("DE") || num.equals("EF")) {
            return 3;
        } else if (num.equals("AED") || num.equals("BEF") || num.equals("CDF") || num.equals("DEF") || num.equals("EFF")) {
            return 4;
        } else if (num.equals("BCD") || num.equals("CDE") || num.equals("DEF") || num.equals("EFD") || num.equals("FED")) {
            return -1;
        } else if (num.equals("ABED") || num.equals("BCDE") || num.equals("CDEF") || num.equals("DEFG") || num.equals("EFGH")) {
            return -2;
        } else if (num.equals("ABCDEF") || num.equals("BCDEFG") || num.equals("CDEFGH") || num.equals("DEFGHI") || num.equals("EFGHIJ")) {
            return -3;
        } else if (num.equals("2020") || num.equals("3030") || num.equals("4040") || num.equals("5050") || num.equals("6060") || num.equals("7070") || num.equals("8080") || num.equals("9090") || num.equals
                ("A0A0") || num.equals("B0B0") || num.equals("C0C0") || num.equals("D0D0") || num.equals("E0E0") || num.equals("F0F0")) {
            return 1;
        } else {
            return 0;
        }
    }
}
