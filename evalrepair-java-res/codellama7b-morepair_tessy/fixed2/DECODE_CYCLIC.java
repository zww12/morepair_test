package humaneval.buggy;

import java.util.ArrayList;

public class DECODE_CYCLIC {
  static int cnt;
  public static String fix(String s) {
    String str = s;
    while (s.length() > 0 && cnt++ < 100) {
      s = new Cyclic(0).encode_cyclic(s);
      if (s.equals(str)) {
        break;
      }
    }
    return s;
  }


  static class Cyclic {
    private int from;
    public Cyclic(int from) {
      this.from = from;
    }

    public String encode_cyclic(String s) {
      ArrayList<String> groups = new ArrayList<String>(); 
      for (int i = from; i < s.length(); i+= 3) {
        int end = i + 3;
        if (end > s.length()) {
          end = s.length();
        }
        groups.add(s.substring(i, end));
      } 
      int remain = s.length() % 3;
      
      String g = new String();
      if (remain > 0) {
        groups.add(s.substring(s.length()-remain));
      }
      for (String group : groups) {
        g += group.substring(1)+group.substring(0, 1);
      }
      return g;
    }
  }

  public static void main(String[] args) {
    test("abcdefghijklmnopqrstuvwxyz1234567890!@#$%^&*()?");
    test("CYCLIC");
    test("1234");
  }

  private static void test(String str) {
    System.out.println(str+" - "+fix(str));
  }

}
