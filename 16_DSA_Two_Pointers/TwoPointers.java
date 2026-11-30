public class TwoPointers 
{

    /*void printLefttoRight(int[] nums) 
    {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) 
        {
            if (left == right)
            {
                System.out.println(nums[left]);
            }
            else
            {
                System.out.println(nums[left] + " --> " + nums[right]);
            }

            left++;
            right--;
        }
    }*/


    void printStartFromCentreAndMoveAway(int[] nums)
    {
        int left;
        int right;
        if(nums.length % 2 == 0)//even legth array
        {
            left = nums.length/2 - 1;
            right = nums.length/2;

        }
        else
        {
            left = nums.length/2;
            right = left;
        }

        while(left >=0 && right < nums.length )
        {
            if (left == right)
            {
                System.out.println(nums[left]);
            }
            else
            {
                System.out.println(nums[left] + " --> " + nums[right]);
            }

            left--;
            right++;
        }
    }

    

    public static void main(String[] args) 
    {
        TwoPointers obj = new TwoPointers();

        // int[] nums = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        // int[] nums2 = {1,2,3,4,5,6,7,8};

        int[] nums = {1, 2, 3, 4, 5, 6};

       
        int[] nums2 = {1,2,3,4,5};


        // obj.printLefttoRight(nums);
        // obj.printLefttoRight(nums2);

        obj.printStartFromCentreAndMoveAway(nums);

         System.out.println();
        System.out.println("when arr length is odd");
        obj.printStartFromCentreAndMoveAway(nums2);
    }
}