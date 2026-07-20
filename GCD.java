/* 
// gabreil lame optimization
 while(a!=0 && b!=0)
        {
            if(a>b)
            {
                a=a%b;
            }
            else
            {
                b=b%a;
            }
        }
        if(a!=0)
        {
            return a;
        }
        else
        {
            return b;
        }*/

/* 
// euclids algoeithm
public class GCD
{
    
    public static void main(String[] args)
    {
        int a= 20;
        int b=15;
        int lar;
        if (a>b)
        {
            lar=a;
        }
        else
        {
            lar=b;
        }
        while(a!=b)
        {
            if (a>b)
            {
                a=a-b;
            }
            else
            {
                b=b-a;
            }
        }
        System.out.println("GCD: " + a);
    }
}*/
/* //brute force method
public class GCD {
    public static void main(String[] args)
    {
int a = 20;
int b=15;
int min;
if (a>b)
{
    min=b;
}
else
{
    min=a;
}
System.out.println("Min: " + min);
for (int i=min;i>=1;i--)
{
    if (a%i==0 && b%i==0)
    {
        System.out.println("GCD"+i);
        break;
    }
}
    }
}
*/