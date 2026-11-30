import  java.util.*;
public class Factorial 
{
    public static void main(String[] args) 
    {
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter a number to get n natural number : ");
        int number = sc.nextInt();

        int fact = 1;

        for (int i=1;i<=number;i++)
        {
            fact = fact*i;
        }
        System.out.println(fact);
        sc.close();


    }
}
