public static List<Integer> derivative(List<Integer> xs) {
        List<Integer> result = new ArrayList<Integer>();
        for (int i = 1; i < xs.size(); i++)
            if (i == xs.size() - 1) result.add(xs.get(i));
            else result.add(0);
        return result;
    }
