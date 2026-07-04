public static String decimal_to_binary(int n){
        if(n==0)
            return "db0db";
        int s=1;
        while(n>0){
            if(n%2==0){
                n=n/2;
                s=s*2;
            }
            else{
                n=n/2-1;
                s=s*2;
                n=n-1;
                }
        }
        return "db"+Integer.toString(s)+"db";
    }
