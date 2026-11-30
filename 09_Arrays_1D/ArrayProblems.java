public class ArrayProblems 
{
    public static int getSumOfNumEndWithDigit(int[] arr, int digit) 
    {
        int sum = 0;
    
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 10 == digit) {
                sum += arr[i];
            }
        }
    
        return sum;
    }
    public static void main(String[] args) 
    {
        int[] arr = {25, 34, 86, 93, 104};
        System.out.println(getSumOfNumEndWithDigit(arr, 4));

        
    }
    
}
