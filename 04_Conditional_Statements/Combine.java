import java.util.* ;
public class Combine 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your agae : ");
        int age = sc.nextInt();

        System.out.println("Enter your height : ");
        int height = sc.nextInt();

        System.out.println("Enter your percentage : ");
        double percentage = sc.nextDouble();

        System.out.println("Are you medically fit : ");
        boolean medicalfit = sc.nextBoolean();

        System.out.println("\n=========AND(&&)=========");
        System.out.println("all condition must be true");

 
        if (age>=18 && height >=170 && medicalfit)
        {
            System.out.println("Eligible for army");
        }
        else{
            System.out.println("not eligible for army");
        }


        System.out.println("\n=======OR(||)=======");
        System.out.println("any one condition must be true");

        if (percentage>=90 || medicalfit)
        {
            System.out.println("special consideration");
        }
        else{
            System.out.println("no spcl consideration");
        }
        

        //reverse the boolean

        if (!medicalfit){
            System.out.println("failed");
        }
        else{
            System.out.println("passed");
        }
        //combine all perators
        System.out.println("Combine all operators");

        if ((age>=18 && height>=170) && (percentage>=90 || medicalfit))
        {
            System.out.println("final selection eligible");
        }
        else{
            System.out.println("manega hogu");
        }
    }
}
