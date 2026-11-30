public class MatrixLevel2 
{

    static int sumOfMatrix(int[][] nums)
    {
        int sum =0;
        for(int i =0; i<nums.length;i++)
        {
            for(int j = 0; j<nums[i].length;j++)
            {
                sum+=nums[i][j];

            }

        }

        return sum;
    }


    static int getMax(int[][] nums)
    {
        int max = nums[0][0];
        for(int i = 0; i<nums.length; i++)
        {
            for(int j = 0; j< nums[i].length; j++)
            {
                if(nums[i][j] > max)
                {
                    max = nums[i][j];
                }
            }
        }
        return max;
    }


    static int getMin(int[][] nums)
    {
        int min = nums[0][0];
        for(int i = 0; i<nums.length; i++)
        {
            for(int j = 0; j< nums[i].length; j++)
            {
                if(nums[i][j] < min)
                {
                    min = nums[i][j];
                }
            }
        }
        return min;
    }


    static int[] countEvenOddNumbers(int[][] nums)
    {
        int countEven = 0;
        int countOdd = 0;

        for(int i= 0; i<nums.length; i++)
        {
            for(int j = 0; j<nums[i].length; j++)
            {
                if(nums[i][j] %2 == 0)
                {
                    countEven++;
                }
                else
                {
                    countOdd++;
                }
            }
        }
        return new int[]{countEven, countOdd};
    }


    public static boolean isKeyPresent(int[][] nums, int key)
    {
        for(int i =0; i< nums.length; i++)
        {
            for(int j = 0; j<nums[i].length; j++)
            {
                if(nums[i][j] == key)
                {
                    System.out.println("Element found ");
                    return true;
                }
                
            }
        }
        System.out.println("element not found");
        return false;
    }
    public static void main(String[] args) 
    {
        int[][] nums={{3,5,9}, {7,6,2}, {4,8,1}};

        System.out.println(sumOfMatrix(nums));

        System.out.println(getMax(nums));

        System.out.println(getMin(nums));

       int[] result = countEvenOddNumbers(nums);
       System.out.println("Even count : " + result[0] + " Count Odd : " + result[1]);

       System.out.println(isKeyPresent(nums, 8));
       System.out.println(isKeyPresent(nums, 10));
        
    }
    
}
