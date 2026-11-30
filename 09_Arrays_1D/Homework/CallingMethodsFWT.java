public class CallingMethodsFWT
{
    public static void main(String[] args) 
    {
        FWTQuestions obj = new FWTQuestions();

        int[] arr ={0,-1,10,20,30,40,0,0,0,-8,-10,-88}; 

        int result4 = obj.countZeros(arr);
        System.out.println(result4);

        obj.findMax(arr);

        obj.findMin(arr);

        obj.countNegativenums(arr);

        int[] nums = {1, 2, 3, 4};

        int[] result = obj.runningSum(nums);
    
        for (int i = 0; i < result.length; i++)
        {
            System.out.print(result[i] + " ");
        }
        System.out.println();


        
        int[] arr1 = {0, 2, 6, 5, 4, 3, 1};

        int[] resu = obj.buildArray(arr1);

        for (int i = 0; i < resu.length; i++)
        {
            System.out.print(resu[i] + " ");
        }
        System.out.println();


        int[] arr2 = {1,2,3,4};

        int[] answer = obj.concatinationOfArray(arr2);

        for (int i = 0; i < answer.length; i++)
        {
            System.out.print(answer[i] + " ");
        }
        System.out.println();


        int[] arr3 = {8, 3,2, 1 , 6, 10, 9};

        int[] result3 = obj.smallerNumbersThanCurrent(arr3);

        for (int i = 0; i < result3.length; i++)
        {
            System.out.print(result3[i] + " ");
        }


        

       
        

        
    }
}