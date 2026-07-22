public class Palindrome {
    static boolean isPalindrome(int n) {
        // code here
        int ori=n;
        int rev=0;
        while(n!=0)
        {
            rev=rev*10+(n%10);
            n=n/10;
        }
        if(rev==ori)
        {
            return true;
        }
        return false;
    }
    public static void main(String[] args)
        {
            System.out.println(isPalindrome(121));
        }
    
}
