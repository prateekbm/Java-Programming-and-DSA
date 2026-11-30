public class Methods 
{
    public static void greet()
    {
        System.out.println("Hello");
    }

    public static void printsum(int x , int y)
    {
        int sum = x+y;
        System.out.println(sum);
    }
    public static int getnumber()
    {
        return 100;
    }
    public static int maxnum(int a, int b)
    {
        if (a>b)
            return a;
        else 
            return b;
    }
    
    
    public static void main(String[] args) 
    {
        int a = 10;
        int b = 20;
        greet();
        printsum(a,b);
        getnumber();
        maxnum(a, b);
    }
}
