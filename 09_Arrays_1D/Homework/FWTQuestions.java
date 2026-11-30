public class FWTQuestions
{
    //Count Zeros using FWT
    public int countZeros(int[] arr)
    {
        if (arr == null || arr.length == 0)
        {
            System.out.println("Invalid array");
            return -1;
        }

        int count = 0;

        for (int i = 0; i < arr.length; i++)
        {
            if (arr[i] == 0)
            {
                count++;
            }
        }

        return count;
    }



    //Find Maximum using FWT

    public void findMax(int[] arr)
    {
        if (arr == null || arr.length == 0)
        {
            System.out.println("Invalid array");
            return;
        }

        int max = arr[0];

        for (int i = 1; i < arr.length; i++)
        {
            if (arr[i] > max)
            {
                max = arr[i];
            }
        }

        System.out.println("Maximum: " + max);
    }


    //Find Min Using FWT
    public void findMin(int[] arr)
    {
        if (arr == null || arr.length == 0)
        {
            System.out.println("Invalid array");
            return;
        }

        int min = arr[0];

        for (int i = 1; i < arr.length; i++)
        {
            if (arr[i] < min)
            {
                min = arr[i];
            }
        }

        System.out.println("Minimum : " + min);
    }


    //Count negative numbers

    public void countNegativenums(int[] arr)
    {
        if (arr == null || arr.length == 0)
        {
            System.out.println("Invalid array");
            return;
        }

        int countNegative = 0;

        for (int i = 1; i < arr.length; i++)
        {
            if (arr[i] < 0)
            {
                countNegative++;
            }
        }

        System.out.println("Count of Negative numbers is  : " + countNegative);
    }


    //Question 1480 

    public int[] runningSum(int[] nums)
    {
        if (nums == null || nums.length == 0)
        {
            System.out.println("Invalid array");
            return new int[0];
        }
    
        int sum = 0;
    
        for (int i = 0; i < nums.length; i++)
        {
            sum += nums[i];
            nums[i] = sum;
        }
    
        return nums;
    }

    //Question number 1920

    public int[] buildArray(int[] arr1)
    {
        int[] ans = new int[arr1.length];

        for(int i =0; i< arr1.length; i++)
        {
            ans[i] = arr1[arr1[i]];
        }
        return ans;

    }

    //Question number 1929


    public int[] concatinationOfArray(int[] arr2)
    {
        int[] ans = new int[arr2.length*2];

        for(int i =0; i<arr2.length; i++)
        {
            ans[i] = arr2[i];
            ans[i+arr2.length]=arr2[i];
        }

        return ans;
    }


    //Question number 1365
    public int[] smallerNumbersThanCurrent(int[] arr3)
    {
        int[] result = new int[arr3.length];

        for(int i = 0; i<arr3.length; i++)
        {
            int count = 0;
            for(int j = 0; j<arr3.length; j++)
            {
                if(arr3[i] > arr3[j])
                {
                    count++;
                }
            }
            result[i] = count;
        }

        return result;

    }



    





}
