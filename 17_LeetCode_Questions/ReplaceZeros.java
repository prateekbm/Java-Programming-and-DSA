public class ReplaceZeros 
{
    static void replaceZeroesFromStart(int[] arr) 
    {
        if (arr == null || arr.length == 0) 
        {
            System.out.println("Array is null or empty");
            return;
        }

        int index = 0;

        // Move non-zero elements to the beginning
        for (int i = 0; i < arr.length; i++) 
        {
            if (arr[i] != 0) 
            {
                arr[index] = arr[i];
                index++;
            }
        }

        // Add zeros at the end when all no zeros move to start in order
        while (index < arr.length) 
        {
            arr[index] = 0;
            index++;
        }
    }

    static void printArray(int[] arr) 
    {

        if (arr == null) 
        {
            System.out.println("Array is null");
            return;
        }

        for (int i = 0; i < arr.length; i++) 
        {
            System.out.print(arr[i] + " " );
        }

        System.out.println();
    }

    public static void main(String[] args) 
    {

        // TestCase 1
        int[] arr1 = {0, 1, 0, 3, 12};
        replaceZeroesFromStart(arr1);
        printArray(arr1);

        // TestCase 2
        int[] arr2 = {0, 0, 1, 2, 3};
        replaceZeroesFromStart(arr2);
        printArray(arr2);

        // TestCase 3
        int[] arr3 = {1, 2, 3, 0, 0};
        replaceZeroesFromStart(arr3);
        printArray(arr3);

        // TestCase 4:When All zeros
        int[] arr4 = {0, 0, 0, 0};
        replaceZeroesFromStart(arr4);
        printArray(arr4);

        // TestCase 5:When No zeros
        int[] arr5 = {1, 2, 3, 4};
        replaceZeroesFromStart(arr5);
        printArray(arr5);

        // TestCase 6:when Single element
        int[] arr6 = {0};
        replaceZeroesFromStart(arr6);
        printArray(arr6);

        // Testase 7:When it is Empty array
        int[] arr7 = {};
        replaceZeroesFromStart(arr7);
        printArray(arr7);

        // TestCase 8:Check if it works for Negative numbers
        int[] arr8 = {-1, 0, 5, 0, -3};
        replaceZeroesFromStart(arr8);
        printArray(arr8);

        // TestCase 9: Null array
        int[] arr9 = null;
        replaceZeroesFromStart(arr9);
    }
}
