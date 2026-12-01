
import java.util.*;

public class NumbersZeroToN 
{
    static void printNumbersZeroToN(int n)
    {
        if(n < 0)
        {
            return ;
        }
        printNumbersZeroToN(n-1);
        System.out.print(n + " ");


        
    }

    static void printNumbersNToZero(int n)
    {
        if(n < 0)
        {
            return ;
        }
        System.out.print(n + " ");
        printNumbersNToZero(n-1);
        


        
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        printNumbersZeroToN(n);
        System.out.println();
        printNumbersNToZero(n);

        
        sc.close();
    }
}
