package humaneval.buggy;

/*
 * You have to write a function which validates a given date string and
    returns True if the date is valid otherwise False.
    The date is valid if all of the following rules are satisfied:
    1. The date string is not empty.
    2. The number of days is not less than 1 or higher than 31 days for months 1,3,5,7,8,10,12. And the number of days is not less than 1 or higher than 30 days for months 4,6,9,11. And, the number of days is not less than 1 or higher than 29 for the month 2.
    3. The months should not be less than 1 or higher than 12.
    4. The date should be in the format: mm-dd-yyyy

    for example: 
    valid_date('03-11-2000') => True

    valid_date('15-01-2012') => False

    valid_date('04-0-2040') => False

    valid_date('06-04-2020') => True

    valid_date('06/04/2020') => False
 */

public class VALID_DATE {
    public static boolean valid_date(String date) {
        try {
            int slash = date.indexOf("/");
            if (slash!= -1) {
                return false;
            }
            String year = date.substring(date.length()-4);
            String month = date.substring(0, 2);
            String day = date.substring(3, 5);
            if(month.equals("02")) {
                if(Integer.parseInt(year) % 4!= 0 || Integer.parseInt(year) % 400 == 0) {
                    return false;
                }
            }
            return!(Integer.parseInt(day) < 1 || Integer.parseInt(day) > 31
                || Integer.parseInt(month) < 1 || Integer.parseInt(month) > 12) && (Integer.parseInt(month) == 2 && Integer.parseInt(day) == 28 || Integer.parseInt(month) == 2 && Integer.parseInt(day) == 29 || (Integer.parseInt(month)!= 2 && (Integer.parseInt(day) < 1 || Integer.parseInt(day) > 30) && (Integer.parseInt(month)!= 4 && Integer.parseInt(month)!= 6 && Integer.parseInt(month)!= 9 && Integer.parseInt(month)!= 11)))
                || Integer.parseInt(day) == 31 && (Integer.parseInt(month) == 4 || Integer.parseInt(month) == 6 || Integer.parseInt(month) == 9 || Integer.parseInt(month) == 11) || Integer.parseInt(day) == 30 && (Integer.parseInt(month) == 2 || Integer.parseInt(month) == 6 || Integer.parseInt(month) == 9 || Integer.parseInt(month) == 11) ;
        } catch (Exception e) {
            return false;
        }
    }
}
