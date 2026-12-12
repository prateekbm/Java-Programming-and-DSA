public class DemosCharArrays 
{

    public static void demo1()
    {
        char[] temp = new char[5];

        for(int i = 0; i<temp.length; i++)
        {
            System.out.print(temp[i] + " ");
        }
        System.out.println();

    }

    public static void demo2()
    {
        char[] temp = {65,66,67,68};

        for(int i = 0; i< temp.length; i++)
        {
            System.out.print(temp[i] + " ");
        }
        System.out.println();
    }

    public static void demo3()
    {
        char[] temp = new char[5];

        temp[0] = 'A';
        temp[1] = 'B';

        for(int i = 0; i<temp.length; i++)
        {
            System.out.print(temp[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) 
    {
        demo1();
        demo2();
        demo3();

        
    }




    
}
