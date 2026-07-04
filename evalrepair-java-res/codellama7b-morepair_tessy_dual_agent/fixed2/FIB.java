/*
 * Programmer: Gagan Ganapathy
 * Date of Completion: 10/02/2021
 * Name: pFib
 * Purpose: This program computes then'th number of the Fibonacci sequence
 */

import java.util.*;
 public class ANCHOR
 {
  private static int Fib (int n)
  {
   int fn1 = 0, fn2 = 1;
   if (n == 0)
   {
    return 0;
   }
   if (n == 1)
   {
    return 1;
   }
   for (int i = 2; i <= n; i++)
   {
    int f = fn1 + fn2;
    fn1 = fn2;
    fn2 = f;
   }
   return f;
  }
  public static void main(String[] args)
  {
   Scanner sc = new Scanner(System.in);
   int n;
   System.out.print("Enter the value for n: ");
   if (sc.hasNextInt())
   {
    n = sc.nextInt();
   }
   else
   {
    n = 0;
   }
   System.out.println("The " + n + " number in the Fibonacci sequence is " + Fib(n));
  }
 }
