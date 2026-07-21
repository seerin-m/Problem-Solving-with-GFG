    // Function to check if a number is prime or not

public class Prime {
// optimized approach: check all numbers from 2 to sqrt(n) and see if they divide n. If they do, return false. Finally, return true.
    static boolean isPrime2(int n) {
    if (n <= 1) return false;
    if (n == 2) return true;
    if (n % 2 == 0) return false;

    for (int i = 3; i * i <= n; i += 2) {
        if (n % i == 0)
            return false;
    }

    return true;
}
// inefficient approach: check all numbers from 1 to n and see if they divide n. If they do, return false. Finally, return true.
    static boolean isPrime(int n) {

        boolean flag = true ;
        if(n<=1)
        {
            flag = false;
        }

       else
       {
        for (int i=1;i<=n;i++)
        {
            if(n%i==0 && i!=1 && i!=n)
            {
                flag = false;
                break;
            }
            else 
            {
                flag = true;
            }
        }
        
       }
       return flag;
        // code here
        
    }


    public static void main(String[] args) {
        System.out.println(isPrime(13));
        System.out.println(isPrime(100));
        System.out.println(isPrime(19));
        System.out.println(isPrime2(13));
        System.out.println(isPrime2(100));
        System.out.println(isPrime2(19));
    }
    
}
