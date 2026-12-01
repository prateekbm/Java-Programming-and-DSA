import java.util.*;
public class FibonacciSeries 
{
    static int fibonacciSeriesNum(int n)
    {
        if(n <= 1)
        {
            return 1;
        }

        return fibonacciSeriesNum(n-1) + fibonacciSeriesNum(n-2);
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int n = sc.nextInt();

        for(int i = 0; i <= n; i++)
        {
            System.out.print(fibonacciSeriesNum(i) + " ");
        }

        sc.close();
    }
}
