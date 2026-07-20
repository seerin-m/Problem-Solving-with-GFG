import java.io.*;
import java.math.BigInteger;
public class Lastdig
{
        public int getLastDigit(String a, String b) {
            int A = Integer.parseInt(a);
      int B = Integer.parseInt(b);
      System.out.println(A + ", " + B);

      BigInteger result = BigInteger.ONE;
BigInteger x =  BigInteger.valueOf(A);
for (int i = 0; i < B; i++) {
    result = result.multiply(x);
}
      System.out.println("C: " + result);
      System.out.println("C: " + Math.pow(A, B));
      BigInteger bigNum = BigInteger.valueOf(result.intValue());

int num = bigNum.intValue();
      int last=num%10;
      System.out.println("Last: " + last);
      return last;

        }
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        Lastdig obj = new Lastdig();
        System.out.println(obj.getLastDigit("69","13"));
    }
}