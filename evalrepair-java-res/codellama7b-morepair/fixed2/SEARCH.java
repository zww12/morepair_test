package humaneval.correct;

/* You are given a non-empty array of positive integers. Implement a function that finds and returns
the first element in the array that is greater than zero and has a frequency greater than or equal
to the value of that element. If no such element exists, the function should return -1.

In this problem, the frequency of a number is defined as the number of times it appears in the array.

The function signature should be:
int search(int[] lst)

Test cases:
search([4, 1, 2, 2, 3, 1]) == 2
search([1, 2, 2, 3, 3, 3, 4, 4, 4]) == 3
search([5, 5, 4, 4, 4]) == -1

Hints:
- You will need to iterate through the array.
- You may need to use an additional data structure to count the frequency of each element.
- The code should check the frequency of each element and compare it to the element itself.
- If the element has a frequency greater than or equal to its value, and is greater than zero, it is
  a valid result.
- You should also consider the base case where no such element exists.

Explanation:
The idea is to keep track of the maximum frequency seen so far and the corresponding element that
matched that maximum frequency. Initialize these values to -1 before the loop. When we encounter
an element that is greater than zero and has a frequency greater than or equal to its value, we
update these if it is the first or if the current maximum frequency is less than the current element's
frequency. Finally, return the corresponding element if it was updated, and -1 otherwise.

After making these changes, the code snippet below should work correctly:
