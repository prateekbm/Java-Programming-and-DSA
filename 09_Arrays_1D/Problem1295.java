
public class Problem1295 
{
    public int countEvendigits(int[] arr)
    {
        int count = 0;

        for(int i = 0; i < arr.length; i++)
        {
            int num = arr[i];
            int digit = 0;

            while(num != 0)
            {
                num = num / 10;
                digit++;
            }

            if(digit % 2 == 0 && digit != 0)
            {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) 
    {
        Problem1295 obj = new Problem1295();

        int[] arr = {10, 1, 623, 9182863, 823, 927382, 196, 00};

        System.out.println(obj.countEvendigits(arr));
    }
}
