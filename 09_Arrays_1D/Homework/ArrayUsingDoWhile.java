public class ArrayUsingDoWhile 
{
    void printArrays(Boolean [] arr)
    
    {
        int i =0;
        do
        {
            System.out.println(arr[i]);
            i++;
        }while(i<arr.length);
        System.out.println();
    }

    void firstLastMid(Boolean[] arr)
    {
        int i=0;
        do
        {
            System.out.println("First " + arr[0]);
            System.out.println();
            System.out.println("Mid is " + arr[arr.length/2]);
            System.out.println();
            System.out.println("Last is " + arr[arr.length-1]);
            System.out.println();
            i++;
        }while(i<arr.length);
    }

    void changeArray(Boolean[] arr)
    {
        arr[2]=false; 
        int i = 0;
        do
        {
            System.out.print(arr[i] + " ");
            i++;
        }while(i<arr.length);
    }
    public static void main(String[] args) 
    {
        ArrayUsingDoWhile obj = new ArrayUsingDoWhile();

        Boolean[] arr = {true, false, true, true, false};
        obj.printArrays(arr);
        obj.firstLastMid(arr);
        obj.changeArray(arr);

    }
}
