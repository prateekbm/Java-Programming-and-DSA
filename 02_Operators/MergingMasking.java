public class MergingMasking 
{
    public static void main(String[] args) 
    {
        System.out.println("MERGING");

        int first = 5;
        int second = 10;
         int result = (first << 4 | second);
         System.out.println(result);


        System.out.println("MASKING");

        int number = 90;
        int result1 = number & 15;
        System.out.println(result1);
    }
}
