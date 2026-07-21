// goal: Given an integer n, return all the divisors of n in the ascending order.

//optimized approach: check all numbers from 1 to sqrt(n) and see if they divide n. If they do, add them to the result array. Finally, return the result array.
import java.util.ArrayList;
public class DivisorsOfALL
{
static ArrayList<Integer> getDivisors(int n) {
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
     return result;
        }
     public static void main(String[] args)
     {
System.out.println(getDivisors(12));
System.out.println(getDivisors(100));
System.out.println(getDivisors(25));
     }
        }
        



/* 
//brute force approach: check all numbers from 1 to n and see if they divide n. If they do, add them to the result array. Finally, return the result array.

import java.util.ArrayList;

public class DivisorsOfALL
{
    static int[] divisors(int n)
    {
        int[] result = new int[n];
        for (int i=n;i>=1;i--)
        {
            if(n%i==0)
            {
result[i-1] = i;
            }
        }
        System.out.println(java.util.Arrays.toString(result));
        int count=0;
        for(int i=0;i<n;i++)
        {
            if (result[i]!=0)
            {
                count++;
            }
        }
        System.out.println("count: "+count);
int[] res = new int[count];
int j=0;
for (int i=0;i<n;i++)
{
    if(result[i]==0)
    {
continue;
    }
    else
    {
        res[j]=result[i];
        j++;
    }
    }
     return res;
}

//Arraylist approach: check all numbers from 1 to n and see if they divide n. If they do, add them to the result array. Finally, return the result array.
        static ArrayList<Integer> getDivisors(int n) {
        
         ArrayList<Integer> result = new ArrayList<>();
        for (int i=1;i<=n;i++)
        {
            if(n%i==0)
            {
result.add(i);
            }
            else
            {
                continue;
            }
        }
        
     return result;
        
    }
    
    public static void main(String[] args)
    {
        int n = 12;
        System.out.println(java.util.Arrays.toString(divisors(n)));
        System.out.println(getDivisors(n));
    }
}*/