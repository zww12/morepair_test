package humaneval.buggy;

import java.util.HashMap;
import java.util.Set;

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
        Set set = dict.keySet();
        for (Object o : set) {      
            if (!(o instanceof String)) {
                return false;
            }
            String str = o.toString();
            boolean flag = true;
            for (char c : str.toCharArray()) {
                if (c > 90 || c < 65) {
                    flag = flag && false;
                    break;
                }
            }
            if (flag) {
                return str.toUpperCase().equals(str);
               
            } else {
                flag = true;
                for (char c : str.toCharArray()) {
                    if (c > 122 || c < 97) {
                        flag = flag && false;
                        break;
                    }
                }
                return flag && str.toLowerCase().equals(str);
            }
            
        }
        return false;
    }
}
