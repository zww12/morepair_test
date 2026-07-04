Map<Integer, Integer> balances = new HashMap<>();
   balances.put(2, -15);
   balances.put(3, -15);
   balances.put(4, -10);
   balances.put(5, -10);
   balances.put(6, -25);
   balances.put(7, -10);
   balances.put(8, 0); // Add 0 to the balance for operation 8
   
   for (Integer op : operations) {
       balance += balances.get(op);
   }
