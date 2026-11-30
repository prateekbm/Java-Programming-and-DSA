
public class CountGreaterThanCurrent 
{
    public int[] countGreaterNumbersThanCurrent(int[] arr)
    {
        int[] result = new int[arr.length];

        for(int i = 0; i < arr.length; i++)
        {
            int count = 0;

            for(int j = 0; j < arr.length; j++)
            {
                if(arr[j] < arr[i])
                {
                    count++;
                }
            }

            result[i] = count;
        }

        return result;
    }

    public static void main(String[] args) 
    {
        CountGreaterThanCurrent obj = new CountGreaterThanCurrent();

        int[] arr = {8, 1, 2, 2, 3};

        int[] result = obj.countGreaterNumbersThanCurrent(arr);

        for(int i = 0; i < result.length; i++)
        {
            System.out.print(result[i] + " ");
        }
    }
}
