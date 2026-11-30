
public class SumofEvenNumbers 
{
    static int sumOfEven(int[] n)
    {
        int sum = 0;
        for(int i = 0; i < n.length; i++)
        {
            if(n[i] % 2 == 0)
            {
                sum += n[i];
            }

            System.out.println(n[i]);
        }
        System.out.println();
        return sum;
    }

    public static void main(String[] args) 
    {
        int[] n = {10, 13, 11, 14, 22, 17, 19};

        int result = sumOfEven(n);

        System.out.println("Sum of even numbers: " + result);
    }
}
