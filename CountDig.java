import java.io.*;
public class CountDig
{
    public int evenlyDivides(int n) {
        int original=n;
        System.out.println("Original: " + original);
        int last=n%10;
        System.out.println("Last digit: " + last);
        int count=0;
int curr;
for (int i=0;i<n;i++)
        {
        n=n/10; //244
        curr=n%10; //4
        if(curr!=0 && original%curr==0)
        {
            count+=1;

        }
    }
        if (last!=0 &&original%last==0)
        {
            count+=1;
        }
        // code here
      return count;  
    }
    public static void main(String[] args)
    {
        CountDig c = new CountDig();
 System.out.println(c.evenlyDivides(666));
    }
    
}