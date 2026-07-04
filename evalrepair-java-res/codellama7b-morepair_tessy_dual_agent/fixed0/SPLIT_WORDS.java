String str = "azds";
int count = 0;
for (int i = 0; i < str.length(); i++) {
    if (Character.isLowerCase(str.charAt(i)) && ((str.charAt(i) - 'a') % 2) == 1) {
        count++;
    }
}
System.out.println(count);
