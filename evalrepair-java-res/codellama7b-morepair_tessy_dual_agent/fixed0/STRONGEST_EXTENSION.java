package com.code.technowage;

public class StrongestExtension {
    
    public static String getStrongestExtension(String className, String[] extensions) {
        int mn = Integer.MAX_VALUE;
        int t = 0;
        for (int i = 0; i < extensions.length; i++) {
            int CAP = 0;
            int SM = 0;
            for (int j = 0; j < extensions[i].length(); j++) {
                if (Character.isUppercase(extensions[i].charAt(j))) {
                    CAP += 1;
                } else if (Character.isLowercase(extensions[i].charAt(j))) {
                    SM += 1;
                }
            }
            t = CAP - SM;
            if (t < mn) {
                mn = t;
            }
        }
        for (int i = 0; i < extensions.length; i++) {
            if (mn == t) {
                return className + "." + extensions[i];
            }
        }
        return "";
    }
}
