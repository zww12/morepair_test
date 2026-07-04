/*
You are given 2 words. You need to return true if the second word or any of its rotations is a substring in the first word
cycpattern_check("abcd","abd") => false
cycpattern_check("hello","ell") => true
cycpattern_check("whassup","psus") => false
cycpattern_check("abab","baa") => true
cycpattern_check("efef","eeff") => false
cycpattern_check("himenss",'simen") => true

*/
#include<stdio.h>
#include<string>
using namespace std;
bool cycpattern_check(string a,string b){
    for (int i=0;i<b.size();i++)
    {
// buggy code
//         string rotate=b.substr(i+1)+b.substr(0,i);
// if (a.find(rotate)!=string::npos) return true;
                <FILL_ME>
    }
    return false;

}
