public class Rec1
{
    static int count =0;

    public static void countCalls(int n)
    {
        count++;

        if(n == 0)
        {
            return;
        }
        countCalls(n-1);
    }

    public static void main(String[] args) 
    {
        countCalls(5);
        System.out.println(count);
        
    }
}