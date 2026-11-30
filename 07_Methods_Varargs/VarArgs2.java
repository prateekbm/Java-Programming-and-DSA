public class VarArgs2 
{
    static void student(String name, int age, int...marks)
    {
        System.out.println(name + " ");
        System.out.println(age + " ");
        for(int m : marks)
        {
            System.out.print(m + " ");
        }
        System.out.println();

    }
    public static void main(String[] args) 
    {
       student("Rohit", 21, 70,80,90);
       student("Amit", 29, 80, 95) ; 
    }
}
