

// Factorial of the a given number 
import java.util.Scanner;
public class Factorial
{
    public static void main (String a[])
    {
        int num , fact=1,i;
        System.out.print("Number whose factorial you want to find ? ");
        Scanner objs=new Scanner (System.in);
        num=objs.nextInt();
        for(i=1;i<=num;i++)
        {
            fact=fact*i;
        }
        System.out.println("Factorial of "+num+"is:"+fact);
    }
}