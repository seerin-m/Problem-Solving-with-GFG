public class PowRev {
    public int reverseExponentiation(int n) {
        int rev=0;
        int original=n;
        while(n!=0)
        {
            rev=rev*10+(n%10);
            n=n/10;
        }
        int b= rev;
        System.out.println(b);
        int a=original;
        System.out.println(a);
        int result=1;
        for (int i=0;i<b;i++)
        {
            result*=a;

        }
        // code here
        return result;
        
    }
    
    public static void main(String[] args) {

        PowRev p = new PowRev();
        System.out.println(p.reverseExponentiation(2));
    }

    
}
