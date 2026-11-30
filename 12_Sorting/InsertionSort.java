
public class InsertionSort 
{
    public void insertionSort(int[] arr)
    {
        for (int i = 1; i < arr.length; i++)
        {
            int key = arr[i];

            int j;

            for (j = i - 1; j >= 0; j--)
            {
                if (arr[j] > key)
                {
                    arr[j + 1] = arr[j];
                }
                else
                {
                    break;
                }
            }

            arr[j + 1] = key;
        }
    }

    public void printElements(int[] arr)
    {
        for(int i = 0; i< arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) 
    {
        InsertionSort obj = new InsertionSort();

        int[] arr = {50, 20, 40, 10, 30};
        

        obj.insertionSort(arr);

        obj.printElements(arr);
    }
}
