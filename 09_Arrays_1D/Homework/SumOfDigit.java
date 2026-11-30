
class SumEndsWith4
{
    public int sumEndsWith4(int[] nums)
    {
        if (nums == null || nums.length == 0)
        {
            System.out.println("Invalid array");
            return 0;
        }

        int sum = 0;

        for (int i = 0; i < nums.length; i++)
        {
            if (nums[i] % 10 == 4 || nums[i] % 10 == -4)
            {
                sum += nums[i];
            }
        }

        return sum;
    }

    public static void main(String[] args)
    {
        SumEndsWith4 obj = new SumEndsWith4();

        int[] arr1 = {14, 23, 44, 35, 64, 18};
        System.out.println(obj.sumEndsWith4(arr1));

        int[] arr2 = {4, 14, 24, 34};
        System.out.println(obj.sumEndsWith4(arr2));

        int[] arr3 = {11, 22, 33, 55};
        System.out.println(obj.sumEndsWith4(arr3));

        int[] arr4 = {4};
        System.out.println(obj.sumEndsWith4(arr4));

        int[] arr5 = {10, 20, 30, 40};
        System.out.println(obj.sumEndsWith4(arr5));

        int[] arr6 = {14, -24, 34, -44};
        System.out.println(obj.sumEndsWith4(arr6));

        int[] arr7 = {0, 4, 10, 14, 20, 24};
        System.out.println(obj.sumEndsWith4(arr7));

        int[] arr8 = {104, 204, 304};
        System.out.println(obj.sumEndsWith4(arr8));

        int[] arr9 = {};
        System.out.println(obj.sumEndsWith4(arr9));

        int[] arr10 = {-14, -34, -54};
        System.out.println(obj.sumEndsWith4(arr10));
    }
}
