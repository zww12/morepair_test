public static String intersection(int[] a, int[] b){
       int l1 = a[0], r1 = a[1];
       int l2 = b[0], r2 = b[1];
       int l = Math.max(l1, l2), r = Math.min(r1, r2);
       int len = 0;
       if (l <= r) {
           len = r - l + 1;
       }
       if (len > 0 && is_prime(len)) {
           return "YES";
       } else {
           return "NO";
       }
    }
