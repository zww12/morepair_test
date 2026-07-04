for (String s : extensions) {
    int CAP = 0;
    int SM = 0;
    for (char c : s.toCharArray()) {
        if (Character.toUpperCase(c) == c) SM += 1;
        if (Character.toLowerCase(c) == c) CAP += 1;
    } 
    val = CAP - SM;
    if (val > val_) {
        val_ = val;
        strong = s;
    }
}
