import java.util.ArrayList;
import java.util.Comparator;

public class PerfectNum
{
    //optimized approach
    static boolean isPerfect(int n) {

        if (n == 1)
            return false;

        int sum = 1;

        for (int i = 2; i * i <= n; i++) {

            if (n % i == 0) {

                sum += i;

                if (i != n / i) {
                    sum += n / i;
                }
            }
        }

        return sum == n;
    }

    //brute force approach
    /*int n=6;
int sum=0;
for (int i=1;i<n;i++)
{
    if(n%i==0)
    {
        sum=sum+i;
    }

}
if(sum==n)
{
    System.out.println(n+" is a perfect number");
}
else
{
    System.out.println(n+" is not a perfect number");
} */
/* 
    //another approach found by me
static boolean isPerfect(int n) {
        // code here
       ArrayList<Integer> result = new ArrayList<>();
         int i=0;
         for (i=1;i*i<=n;i++)
         {
             if (n%i==0)
             {
                 result.add(i);
             }
         }
         //System.out.println(i);
         i--;
         for( ;i>=1;i--)
         {
             if (n%i==0  && i!= n/i)
             {
                 
                 result.add(n/i);
                 
             }
         }
         result.sort(Comparator.reverseOrder());
         int sum = result.stream()
                         .mapToInt(Integer::intValue)
                         .skip(1) 
                         .sum();
        if (sum==n)
        {
            return true;
        }
     return false;
        
    }*/
    public static void main(String[] args)
        {
System.out.println(isPerfect(6));
    
}
}