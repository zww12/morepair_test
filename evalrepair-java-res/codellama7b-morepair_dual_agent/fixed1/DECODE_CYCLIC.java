package humaneval.buggy;

import java.util.ArrayList;

public class DecodeCyclic{
      public static String decode_cyclic(String cyclicEncodedString) {
          if(cyclicEncodedString == null) {
              return null;
          }
          int length = cyclicEncodedString.length();
          int index = 0;
          StringBuilder decodedStringBuilder = new StringBuilder(length);
          while(index < length) {
              int substringLength = 1;
              if(index + substringLength > length || 
                      cyclicEncodedString.charAt(index) == cyclicEncodedString.charAt(index + substringLength)) {
                  substringLength++;
              }
              decodedStringBuilder.append(cyclicEncodedString, index + substringLength, index + substringLength);
              index += substringLength * 2;
          }
          return decodedStringBuilder.toString();
      }
}
