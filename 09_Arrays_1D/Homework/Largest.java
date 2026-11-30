public class Largest 
{
    static int getLargest(int[] arr)
    {
        if (arr.length == 0)
        {
            System.out.println("Array is empty");
            return -1;
        }

        int largest = arr[0];

        for (int i = 1; i < arr.length; i++)
        {
            if (arr[i] > largest)
            {
                largest = arr[i];
            }
        }

        return largest;
    }

    public static void main(String[] args) 
    {
        int[] neg = {-1, -2, -6, -7, -8};
        int[] arr={10,20, 30,-1, -88};
        int[] empty ={};
        int[] zer={0,0,0,10};
        int[] same={1,2,3,5,6,7,7,8,9,10,10};
        int[] arr2 = {77,66,22,33,44};
        int[] arr3 = {120, -1, 8, 25, 0, 0, 3, -1, 101};
        int[] empty1 ={0};
        


        System.out.println(getLargest(arr));
        System.out.println(getLargest(neg));
        System.out.println(getLargest(empty));
        System.out.println(getLargest(zer));
        System.out.println(getLargest(same));
        System.out.println(getLargest(arr2));
        System.out.println(getLargest(arr3));
        System.out.println(getLargest(empty1));

        
    }
}
