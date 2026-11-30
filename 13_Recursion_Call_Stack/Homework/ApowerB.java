public class ApowerB 
{

    public static int power(int a, int b)
    {
        if(a != 0 && b != 0 )
        {
            return a * power(a, b-1);
        }
        else
        {
            return 1;
        }
    }
    public static void main(String[] args) 
    {
        System.out.println(power(2,3));
        
    }
    
}
