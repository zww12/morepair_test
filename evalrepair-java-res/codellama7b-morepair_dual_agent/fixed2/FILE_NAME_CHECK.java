package humaneval.fixed;

/* Create a function which takes a string representing a file's name, and returns
'Yes' if the the file's name is valid, and returns 'No' otherwise.
A file's name is considered to be valid if and only if all the following conditions 
are met:
- There should not be more than three digits ('0'-'9') in the file's name.
- The file's name contains exactly one dot '.'
- The substring before the dot should not be empty, and it starts with a letter from 
the latin alphapet ('a'-'z' and 'A'-'Z').
- The substring after the dot should be one of these: ['txt', 'exe', 'dll']
Examples:
file_name_check("example.txt") # => 'Yes'
file_name_check("1example.dll") # => 'No' (the name should start with a latin alphapet letter) */

public class FILE_NAME_CHECK {
    public static String file_name_check(String file_name) {
        int dot_cnt = 0;
        char[] name = file_name.toCharArray();

        for(char c : name) {
            if(c == '.') {
                dot_cnt += 1;
            }
            if(dot_cnt > 1) {
                return "No";
            }
            if(c < 'a' || c > 'z' && c < '0' || c > '9')
                return "No";
            if(c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z') {
               char first = name[0];
               if(dot_cnt == 1 && first!= '.') {
                  return "Yes";
               }
            }
            if(c >= '0' && c <= '9'){
                if(name.length > 4) {
                    return "No";
                }
            }
        }
        return "Yes";
    }
}
