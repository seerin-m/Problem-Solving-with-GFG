public class RevDig {
    public int reverseDigits(int n) {
        int rev=0;
        while(n!=0)
        {
            rev=rev*10+(n%10);
            //if (n==0){continue;}
            n=n/10;
        }
        // Code here
        return rev;
        
    }
    public static void main(String[] args)
    {
RevDig r = new RevDig();
        System.out.println(r.reverseDigits(200120));

    }
}
