// class Student // reference type created
// {

// }
// public class NonPrimitiveDefault 
// {
//     Student s; // instance  ---> obj must be created
//    public static  void  main(String[] args)
//    {
//           NonPrimitiveDefault obj = new NonPrimitiveDefault();
//           System.out.println(obj.s); // obj ---> [ s =0]
//    }
// }


// class Student // reference type created
// {

// }
// public class NonPrimitiveDefault 
// {
//     static Student s; // instance  ---> obj must be created
//    public static  void  main(String[] args)
//    {
//         //   NonPrimitiveDefault obj = new NonPrimitiveDefault();
//           System.out.println(s); // obj ---> [ s = null]
//    }
// }



class Student
{
}

public class NonPrimitiveDefault 
{
    Student s;   // instance variable

    public static void main(String[] args)
    {
        Student s = null;  // local variable

        System.out.println(s);
    }
}

