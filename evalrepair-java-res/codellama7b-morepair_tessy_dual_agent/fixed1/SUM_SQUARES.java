package humaneval.corrected;

/* This program must create a function that can read a list of integers. Going through the list, if the index is a multiple of 3, it should square the value;
if the index is a multiple of 4 but not a multiple of 3, it should cube the value; otherwise, it should not change the value. After all alterations, the program should calculate
the sum of these new values.

Notes:

- The multiples of 3 and 4 are zero-indexed, meaning that if the length of the list is 5, the indices 0, 3, 6, and 9 would be considered multiples.

- Input format:
  - The first line will contain an integer $n$, indicating the length of the list.
  - The next line will contain $n$ integers separated by spaces.

- Output format:
  - Output one integer, the sum of the modified values in the list.

Data range:

- $0 \le n \le 100$
- If $n > 0$, the list will not be empty and will contain integers from the range $-1000$ to $1000$.

Time limit:
1000ms

Memory limit:
32768KB

Correct the incorrect code provided to produce the desired output. */

import java.util.Scanner;

class CorrectedSUM_SQUARES {
    public static int sum_squares(int[] lst) {
        int result = 0;
        for (int i = 0; i < lst.length; i += 1) {
            if ((i + 1) % 3 == 0 && (i + 1) % 4!= 0) {
                lst[i] *= lst[i];
            } else if ((i + 1) % 3 == 0 && (i + 1) % 4 == 0) {
                lst[i] *= lst[i] * lst[i];
            }
            result += lst[i];
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] lst = new int[n];
        for (int i = 0; i < n; i += 1) {
            lst[i] = sc.nextInt();
        }
        sc.close();
        System.out.println(sum_squares(lst));
    }
}
