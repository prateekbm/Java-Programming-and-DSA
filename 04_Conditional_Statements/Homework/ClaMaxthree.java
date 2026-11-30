public class ClaMaxthree
{
    public static void main(String[] args) 
    {
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
         int c = Integer.parseInt(args[2]);

         if (a>b && a>c)
        {
            System.out.println(a + " is greater among Thrre ");
        }
        else if (b>a && b>c)
        {
            System.out.println(b + "Is greater among three");
        }
        else 
        {
            System.out.println(c + "is greater among three");
        }
    }

}