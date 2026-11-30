public class SumOfDigits 
{
    public static int sumOfDigits(int a)
    {
        int sum = 0;

        if (a == 0)
        {
            return sum;
        }

        sum = (a % 10) + sumOfDigits(a / 10);

        return sum;
    }

    public static void main(String[] args) 
    {
        System.out.println(sumOfDigits(10));
        System.out.println(sumOfDigits(123));
    }
}