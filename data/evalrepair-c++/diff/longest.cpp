/*
Out of vector of strings, return the longest one. Return the first one in case of multiple
strings of the same length. Return None in case the input vector is empty.
>>> longest({})

>>> longest({"a", "b", "c"})
"a"
>>> longest({"a", "bb", "ccc"})
"ccc"
*/
#include<stdio.h>
#include<vector>
#include<string>
using namespace std;
string longest(vector<string> strings){
    string out;
    for (int i=0;i<strings.size();i++)
    {
// buggy code
//         if (strings.size()>out.length()) out=strings[i];
// }
                <FILL_ME>
    return out;
}
