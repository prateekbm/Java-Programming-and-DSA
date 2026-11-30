public class BitwiseOperators 

{
    public static void main(String[] args) 
    {
        int x = 10;
        int y = 6;
        System.out.println("AND : "+ (x & y));
        System.out.println("OR : "+ (x | y));
        System.out.println("XOR : "+ (x ^ y));
        System.out.println(~x);
        System.out.println(~y);
        System.out.println();

        //SHIFTING
        System.out.println("SHIFTING");

        System.out.println("Left shift by 1 : "+ (x << 1));
        System.out.println("Left shift by 2 : "+ (x << 2));
        System.out.println("Right shift by 1 : "+ (x >> 1));
        System.out.println("Right shift by 2 : "+ (x >> 2));

        System.out.println();

        System.out.println("Unsigned right shift");
        int z = -10;
        System.out.println("Signed right shift  : "+ (z >> 1));
        System.out.println("Unsigned right shift : "+(z >>> 1));

    }
}
