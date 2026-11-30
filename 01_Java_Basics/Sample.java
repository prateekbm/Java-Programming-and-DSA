// class Sample
// {
//     static int a;
//     static float b;
//     public static void main(String[] args) 
//     {
//         System.out.println(a);
//         System.out.println(b);
//     }
// }




class InstanceExample
{
    int a;
    public static void main(String[] args)
     {
        InstanceExample b=new InstanceExample();
        System.out.println(b.a);
    }

}