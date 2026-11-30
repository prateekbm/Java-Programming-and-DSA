public class Nestedif
 {
    public static void main(String[] args) 
    {
        int age = 25;
        boolean medicalfit = true;
        boolean physicalfit = true;

        if (age >=18)
        {
            if (medicalfit)
            {
                if (physicalfit)
                {
                    System.out.println("SELECTED");
                }
            }
        }

    }
}
