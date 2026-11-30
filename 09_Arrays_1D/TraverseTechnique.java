public class TraverseTechnique 
{
    void printReverseArray(int[] nums)// 10, 20, 30 ,40
    {
        for(int i = nums.length-1; i>=0; i--)
        {
            System.out.print(nums[i] + " ");
        }
        System.out.println();

    }

    void printFirstHalf(int[] nums)
    {
        System.out.println();
        System.out.println("First Half is : ");
        for(int i = 0; i<nums.length/2 ; i++)
        {
            
            System.out.print(nums[i] + " ");
        }
    }

    void getIndexAndValue(int[] nums)
    {
        System.out.println("\n");
        for(int i =0; i<nums.length ; i++)
        {
            System.out.println("Index : " +  i + " " + "Value : " + nums[i]);
        }
    }

    void printSecondHalf(int[] nums)
    {
        System.out.println();
        System.out.println("Second Half is : ");
        
        for (int i = nums.length / 2; i < nums.length; i++)
        {
            System.out.println(nums[i]);
        }
        System.out.println();
    }
    void printAlternateFromStart(int[] nums)
    {
        System.out.println("Alternate from Start");
        for (int i = 1 ; i < nums.length; i=i+2)
        {
            System.out.print(nums[i] + " ");
        }

    }


    void printAlternateFromEnd(int[] nums)
    {
        System.out.println("Alternate from end");
        for (int i = nums.length-1 ; i >= 0; i=i-2)
        {
            System.out.print(nums[i] + " ");
        }
        System.out.println();

    }


    void printEvenIndexValues(int[] nums)
    {
        System.out.println();
        System.out.println("Even index values :");
        for(int i = 0; i<=nums.length-1; i++)
        {
            if(i % 2 == 0)
            {
                System.out.println("Index : " +  i + " " + "Value : " + nums[i]);
            }
        }
    }

    void printGreaterThanGivenNumber(int[] nums, int number)
    {
        System.out.println("\n");
        System.out.println("Greter than the " + number + " are : ");
        for(int i =0; i<nums.length; i++)
        {
            if(nums[i] > number )
            {
                System.out.print(nums[i] + " ");
            }
        }
    }


    void printOddIndexValues(int[] nums)
    {
        System.out.println();
        
        System.out.println("Odd index values :");
        for(int i = 0; i<=nums.length-1; i++)
        {
            if(i % 2 != 0)
            {
                System.out.println("Index : " +  i + " " + "Value : " + nums[i]);
            }
        }
    }

    void printBetweenGivenNumbers(int[] nums, int num1, int num2)
    {
        System.out.println("\n");
        for(int i = 0; i<nums.length; i++)
        {
            if(nums[i] > num1 && nums[i] < num2)
            {
                System.err.print(nums[i] + " ");
            }
        }
    }


    void printNumbDivisibleByNum(int[] nums, int num3)
    {
        System.out.println("\n");
        for(int i = 0; i<nums.length; i++)
        {
            if(nums[i] % num3 == 0)
            {
                System.err.print(nums[i] + " ");
            }
        }
    }
    public static void main(String[] args) 
    {
        TraverseTechnique obj = new TraverseTechnique();

        int[] nums = {10, 20, 30, 40};
        int number = 10;
        int num1 = 10;
        int num2 = 40;
        int num3 = 20;

        obj.printReverseArray(nums);
        obj.getIndexAndValue(nums);
        obj.printFirstHalf(nums);
        obj.printSecondHalf(nums);
        obj.printAlternateFromEnd(nums);
        obj.printAlternateFromStart(nums);
        obj.printEvenIndexValues(nums);
        obj.printOddIndexValues(nums);
        obj.printGreaterThanGivenNumber(nums, number);
        obj.printBetweenGivenNumbers(nums, num1, num2);
        obj.printNumbDivisibleByNum(nums, num3);


        
    }
    
}
