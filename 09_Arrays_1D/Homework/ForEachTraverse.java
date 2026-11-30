public class ForEachTraverse 
{

    static void printElements(int[] arr)
    {
        for(int x:arr)
        {
            System.out.println(x);
        }
    }

    static void sumElements(int[] arr)
    {
        int sum =0;
        for(int x : arr)
        {
            // int sum=0;
            sum+=x;
           
        }
         System.out.println("Sum using for each is " + sum);
    }
    public static void main(String[] args) 
    {
        //int sum=0;
        int[] arr = {10,20,30,40};
        printElements(arr);
        sumElements(arr);
    }
}
