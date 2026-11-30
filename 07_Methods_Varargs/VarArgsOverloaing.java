public class VarArgsOverloaing 
{
    static void show(int...x)
    {
        System.out.println(("int type"));
    }

    static void show(double...x)
    {
        System.out.println("Double");
    }
    public static void main(String[] args) 
    {

         show(10);
        show(10,20);
        show(10,20.5,30.6);
    }
    
}
