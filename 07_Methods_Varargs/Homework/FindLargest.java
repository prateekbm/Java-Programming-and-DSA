public class FindLargest
{
    static void show(int... numbers)
    {
        int largest = numbers[0];

        for (int i = 1; i < numbers.length; i++)
        {
            if (numbers[i] > largest)
            {
                largest = numbers[i];
            }
        }

        System.out.println(largest + " is the largest");
    }

    public static void main(String[] args)
    {
        show(10, 20, 30);
        show(45, 12, 89, 34, 67);
        show(100, 50);
    }
}