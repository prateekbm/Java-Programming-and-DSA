public class Table 
{
    public static void main(String[] args) 
    {
        for(int i=1; i<=10; i++)
        {
            for(int table=2; table<=10; table++)
            {
                System.out.print(table * i + "\t");
            }
            System.out.println();
        }
    }
}
