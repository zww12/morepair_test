package human.buggy;
import java.math.*;
import java.io.*;
public class SIMFY {
    public static void main( String[] args)
    {
        System.out.println(simplify("4/8", "2/6"));
    }
    public static boolean simplify(String x, String y)
    {
        BigInteger a = new BigInteger(x.split("/")[0]);
        BigInteger b = new BigInteger("1");
        b = b.multiply(new BigInteger(x.split("/")[1]));
        BigInteger c = new BigInteger(y.split("/")[0]);
        BigInteger d = new BigInteger("1");
        d = d.multiply(new BigInteger(y.split("/")[1]));
        BigInteger numerator = a.multiply(d);
        BigInteger denom = b.multiply(c);

        BigInteger divisor = numerator.divide(denom);
        return divisor.equals(numerator);
            }
    }
