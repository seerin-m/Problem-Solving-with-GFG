import java.util.*;
public class Armstrong {
    public static void main(String[] args) {
        int n = 15; // Example number
        int ori = n;
        int sum=0;
        while(n!=0)
        {
            sum=sum+ (int)Math.pow((n%10),3);
            n=n/10;
        }
        if(sum==ori)
        {
            System.out.println("Armstrong number");
        }
        else
        {
            System.out.println("Not an Armstrong number");
        }
    }
    
}
