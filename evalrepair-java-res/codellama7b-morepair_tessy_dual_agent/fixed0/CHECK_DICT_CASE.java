package humaneval.buggy;

import java.util.HashMap;

// Given a dictionary, return True if all keys are strings in lower 
// case or all keys are strings in upper case, else return False.
// The function should return False is the given dictionary is empty.
// Examples:
// check_dict_case({"a":"apple", "b":"banana"}) should return True.
// check_dict_case({"a":"apple", "A":"banana", "B":"banana"}) should return False.
// check_dict_case({"a":"apple", 8:"banana", "a":"apple"}) should return False.
// check_dict_case({"Name":"John", "Age":"36", "City":"Houston"}) should return False.
// check_dict_case({"STATE":"NC", "ZIP":"12345" }) should return True.

public class CHECK_DICT_CASE {
    public static boolean check_dict_case(HashMap<Object, Object> dict) {
        if (dict.size() == 0)
            return false;
        else {
            int n = dict.size();
            int cnt = 0;
            boolean issmall = true;
            boolean isbig = true;
            for (Object key : dict.keySet()) {
                if (!(key instanceof String)) {
                    return false;
                }
                String str_key = (String) key;
                if (issmall &&!str_key.toLowerCase().equals(str_key)) {
                    issmall = false;
                }
                if (isbig &&!str_key.toUpperCase().equals(str_key)) {
                    isbig = false;
                }
                if (!issmall &&!isbig) {
                    return false;
                }
                cnt++;
                if (cnt == n) {
                    return issmall || isbig;
                }
            }
            return false;
        }
    }
}
