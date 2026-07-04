public static int[] eat(int num, int min, int rem){
        if (num < min){
            while (rem >= min - num){
                rem -= min - num;
                num = 0;
            }
            return new int[]{num, rem};
        }else {
            return new int[]{num - min,rem};
        }
    }
