public class ArrayUsingWhile 
{
    void printElements(int[] arr)
    {
        System.out.println("METHOD 1 PRINTING ELEMENTS :");
        int i = 0;
        while (i<arr.length)
        {
            System.out.print(arr[i] + " ");
            i++;
        }
        System.out.println();
    }
    

    void firstMiddleLast(int[] arr)
    {
        System.out.println();
        System.out.println("First element is " + arr[0]);
        System.out.println();
        System.out.println("Middle element is " + arr[arr.length/2]);
        System.out.println();
        System.out.println("Last element is " + arr[arr.length-1]);
        System.out.println();


    }

    void modifyThirdElement(int[] arr)
    {
        System.out.println("Before modifying");
        
        {
            int i = 0;
            while(i<arr.length)
            {
                System.out.print(arr[i] + " ");
                i++;
    
            }
            System.out.println();
            
        }
        System.out.println("After modifying");
        int i = 0;
        arr[2]=200;
        
        while(i<arr.length)
        {
            System.out.print(arr[i] + " ");
            i++;
        }
        System.out.println();
    }


    void reverseArray(int[] arr)
    {
        int i=arr.length-1;
        while(i>=0)
        {
            System.out.print(arr[i] + " ");
            i--;

        }
        System.out.println();
    }

    void diffOfArray(int[] arr)
    {
        int sum =0;
        int i =0;
        while(i<arr.length)
        {
            sum-=arr[i];
            i++;
            
        }
        System.out.println(sum);
    }
    public static void main(String[] args) 
    {
        ArrayUsingWhile obj = new ArrayUsingWhile();

        int[] arr = {10,20,30,40,50};

        obj.printElements(arr);
        obj.firstMiddleLast(arr);
        obj.modifyThirdElement(arr);
        obj.reverseArray(arr);
        obj.diffOfArray(arr);

    }
    
}
