public class IfElseIf
 {
    public static void main(String[] args) 
    {
        int marks = 70;

        if(marks>=90)
        {
            System.out.println("officer");
        }
        else if(marks>=80)
        {
            System.out.println("ENgineer");
        }
        else if(marks>=70)
        {
            System.out.println("Technician");
        }
        else if(marks>=60)
        {
            System.out.println("Clerk");
        }
        else 
        {
            System.out.println("Not qualified");
        }
    }
}
