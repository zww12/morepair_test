package humaneval.fixed;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.xml.bind.DatatypeConverter;

// Given a string 'text', return its md5 hash equivalent string.
// If 'text' is an empty string, return None.

// >>> string_to_md5('Hello world') == '5ebe2294ecd0e0f0805394b27c85a1bc'

public class STRING_TO_MD5 {
    public static String string_to_md5(String text) throws NoSuchAlgorithmException {
        if (text.equals("")) return null;

        MessageDigest md = MessageDigest.getInstance("MD5");
        md.update(text.getBytes());
        byte[] digest = md.digest();
        return String.format("%32s", DatatypeConverter.printHexBinary(digest)).toLowerCase();
    } 
}
