/*
Filter an input vector of strings only for ones that start with a given prefix.
>>> filter_by_prefix({}, "a")
{}
>>> filter_by_prefix({"abc", "bcd", "cde", "array"}, "a")
{"abc", "array"}
*/
#include<stdio.h>
#include<vector>
#include<string>
using namespace std;
vector<string> filter_by_prefix(vector<string> strings, string prefix){
    vector<string> out={};
    for (int i=0;i<strings.size();i++)
// buggy code
//         if (strings[i].substr(0,prefix.length()-1)==prefix) out.push_back(strings[i]);
// return out;
                <FILL_ME>
}
