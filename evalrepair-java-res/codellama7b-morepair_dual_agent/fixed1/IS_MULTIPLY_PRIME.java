public static boolean is_multiply_prime(int a) {
        for (int i = 2; i*i < a; i += 1){
            if (! is_prime(i)) continue;
            for (int j = i; j*j < a; j += 1) {
                for (int k = j; k*k < a; k += 1) {
                    if (! is_prime(k)) continue;
                    if (i * j * k == a) {
                        System.out.println(i);
                        System.out.println(j);
                        System.out.println(k);
                        System.out.println(i*j*k);
                        return true;
                    }
                }
            }
        }
        return false;
    }
