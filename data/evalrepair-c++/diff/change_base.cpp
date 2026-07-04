/*
Change numerical base of input number x to base.
return string representation after the conversion.
base numbers are less than 10.
>>> change_base(8, 3)
"22"
>>> change_base(8, 2)
"1000"
>>> change_base(7, 2)
"111"
*/
#include<stdio.h>
#include<string>
using namespace std;
string change_base(int x,int base){
    string out="";
    if (x==0) return "0";
    while (x>0)
    {
// buggy code
//         out=out + to_string(x%base);
//         x-=x/base;
// }
                <FILL_ME>
    return out;
}
