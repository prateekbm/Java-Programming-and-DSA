import java.util.Arrays;
public class Recursion 
{
    // Fibonacci using Recursion + Memoization
    public static int fibonacciSeriesNumwithMemoization(int n, int[] memo)
    {
        System.out.println("Value of n = " + n);

        if(n <= 1)
        {
            return n;
        }

        // Check if value is already calculated
        if(memo[n] != -1)
        {
            return memo[n];
        }

        int onePrev = fibonacciSeriesNumwithMemoization(n - 1, memo);

        int twoPrev = fibonacciSeriesNumwithMemoization(n - 2, memo);

        int sum = onePrev + twoPrev;

        // Store calculated value
        memo[n] = sum;

        return sum;
    }

    public static int fibonacciSeriesNum(int n)
    {
        System.out.println("Value of n = " + n);

        if(n <= 1)
        {
            return n;
        }

        // Check if value is already calculated
        
        

        int onePrev = fibonacciSeriesNum(n - 1);

        int twoPrev = fibonacciSeriesNum(n - 2);

        int sum = onePrev + twoPrev;

        // Store calculated value
        
        return sum;
    }


    // Staircase Problem using Recursion
    public static int stepsStaircase(int n)
    {
        if(n <= 1)
            return 1;

        int oneStepPrev = stepsStaircase(n - 1);

        int twoStepPrev = stepsStaircase(n - 2);

        int total = oneStepPrev + twoStepPrev;

        return total;
    }

    public static int stepsStaircaseWithMemoization(int n, int[] memo)
    {
        if(n <= 1)
            return 1;

        if(memo[n] != -1)
        {
            return memo[n];
        }

        int oneStepPrev = stepsStaircase(n - 1);

        int twoStepPrev = stepsStaircase(n - 2);

        int total = oneStepPrev + twoStepPrev;

        memo[n] = total;

        return total;
    }


    // Recursive Print
    public static void recursivePrint(int count)
    {
        if(count == 0)
            return;

        System.out.println("RECURSION count = " + count);

        recursivePrint(count - 1);

        System.out.println("RECURSION count = " + count);

        recursivePrint(count - 1);
    }


    public static void main(String[] args) 
    {
        // Fibonacci
        int size = 6;

        int[] memo = new int[size + 1];

        Arrays.fill(memo, -1);

        int result = fibonacciSeriesNumwithMemoization(size, memo);

        System.out.print("Fibonacci Result = " + result);


        // Recursive Print
        // int count = 5;

        // recursivePrint(count);


        // // Staircase
        int result1 = stepsStaircaseWithMemoization(size, memo);

        System.out.println("Staircase Result = " + result1);
    }
}
