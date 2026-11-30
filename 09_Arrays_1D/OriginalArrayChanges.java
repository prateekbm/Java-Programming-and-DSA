public class OriginalArrayChanges 
{
    // PRINTS ARRAY AS IT IS--- original array
    static void printArray(int[] arr)
    {
        for(int i=0; i<arr.length; i++)
        {
            System.out.println(arr[i] + " ");
        }
    }

    //Lets change array

    static void changeArray(int[] x)
    {
        System.out.println("BEFORE MODIFICATION");
        printArray(x);
        x[0] = 1000;
        
        System.out.println("AFTER");
        printArray(x);
    }
    public static void main(String[] args) 
    {
        int[] a = {10,20,30,40};
        System.out.println("BEFORE CALLING");
        printArray(a);
        changeArray(a);

        System.out.println("AFTRE CALLLING");
        printArray(a);
        
    }
    
}
