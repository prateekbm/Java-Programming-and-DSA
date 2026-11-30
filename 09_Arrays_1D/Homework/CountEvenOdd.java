
import java.util.Arrays;

public class CountEvenOdd 
{
    public int[] countEvenOdd(int[] arr)
    {
        if (arr.length == 0)
        {
            System.out.println("The array is empty");
            return new int[] {0, 0};
        }

        int countEven = 0;
        int countOdd = 0;

        for (int i = 0; i < arr.length; i++)
        {
            if (arr[i] % 2 == 0)
            {
                countEven++;
            }
            else
            {
                countOdd++;
            }
        }

        return new int[] {countEven, countOdd};
    }

    public static void main(String[] args) 
    {
        CountEvenOdd countEO = new CountEvenOdd();

        int[] arr = {1, 3, 4, 6, 78, 90};

        int[] result = countEO.countEvenOdd(arr);

        System.out.println(Arrays.toString(result));
    }
}
