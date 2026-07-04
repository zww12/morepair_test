package humaneval.fixed;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.xml.bind.DatatypeConverter;

// Given a string 'text', return its md5 hash equivalent string.
// If 'text' is an empty string, return None.

// >>> string_to_md5('Hello world') == 'beec42c5005456c6ad597f6c908a6e58'

public class STRING_TO_MD5 {
    public static String string_to_md5(String text) throws NoSuchAlgorithmException {
        if (text.equals("")) return null;

        MessageDigest md = MessageDigest.getInstance("MD5");
        md.update(text.getBytes());
        byte[] digest = md.digest();
        return DatatypeConverter.printHexBinary(digest).toLowerCase();
    } 
}
