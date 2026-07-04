public static int smallest_change(int[] arr) {
        int result = 0;
        int tmp = 0;
        int flag = 0;
        for (int i = 0; i < arr.length; i += 1) {

            for (int j = arr.length - 1; j >= 0; j -= 1){

                if (arr[i] == arr[j]) {
                    break;
                } else {
                    result += 1;
                }
            }
        }

        return result;
    }
}
