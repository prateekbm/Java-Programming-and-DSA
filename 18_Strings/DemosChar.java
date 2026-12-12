public class DemosChar 
{

    public static void demo1()
    {
        char ch = 'A';

        System.err.println("Character and its ASCII value");
        System.out.println(ch);
        System.out.println((int)ch);
        System.out.println();
    }



    public static void demo2()
    {
        char ch = 65;
        System.out.println("Character of ASCII value");

        System.out.println(ch);
        System.out.println();
    }

    public static void demo3()
    {
        char ch = 'A';
        System.out.println("Printing current and its next Char");
        System.out.println("Current char is : " + ch);
        System.out.println("Next Char is : " + (char)(ch+1));
        System.out.println();
    }

    public static void demo5()
    {
        char ch = 'A';

        System.out.println("Printing char and its Lowercase");

        System.out.println("upper case is : " + ch);
        System.out.println(("Lower case is : ") + (char)(ch+32));
        System.out.println();
    }



    public static void main(String[] args) 
    {
        demo1();
        demo2();
        demo3();
        demo5();
        
    }
    
}
