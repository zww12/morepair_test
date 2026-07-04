public static List<Integer> rolling_max(List<Integer> numbers) {
        List<Integer> result = new ArrayList<Integer>();
        Integer running_max = null;

        for (int i = 0; i < numbers.size(); i++) {
            Integer n = numbers.get(i);
            running_max = Math.max(running_max, n);
            result.add(running_max);
        }
        return result;
    }
