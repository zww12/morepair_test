/*
You are given a vector of integers.
Write a function next_smallest() that returns the 2nd smallest element of the vector.
Return None if there is no such element.

next_smallest({1, 2, 3, 4, 5}) == 2
next_smallest({5, 1, 4, 3, 2}) == 2
next_smallest({}) == None
next_smallest({1, 1}) == None
*/
#include<stdio.h>
#include<vector>
#include<algorithm>
using namespace std;
int next_smallest(vector<int> lst){
    sort(lst.begin(),lst.end());
// buggy code
//     for (int i=1;i<lst.size()-1;i++)
// if (lst[i]!=lst[i-1]) return lst[i];
                <FILL_ME>
    return -1;
}
