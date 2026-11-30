import java.util.*;
public class ScannerClass 
{
    public static void main(String[] args) 
    {
       Scanner sc = new Scanner(System.in); //sc----->[  ]
       
       int a, b, c; //places create maadbeku to store the numbers

       System.out.println("Enter the first number:");//"30"
       a=sc.nextInt();  //30



       System.out.println("Enter the second number:");
       b=sc.nextInt();

       c=a+b;
       System.out.println("Sum is :"+c);


       sc.close();
      


    }
}
