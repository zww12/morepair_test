/*
Given a positive integer n, return the count of the numbers of n-digit
positive integers that start or end with 1.
*/
#include<stdio.h>
using namespace std;
int starts_one_ends(int n){
    if (n<1) return 0;
    if (n==1) return 1;
// buggy code
//     int out=19;
// for (int i=2;i<n;i++)
                <FILL_ME>
        out=out*10;
    return out;
}
