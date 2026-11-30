public class diffbtwstat {

    static int b;     // Static variable
    int c;            // Instance variable

    public static void main(String[] args) {

        // Local variable
        // int a;
        // System.out.println(a);  // Error: a is not initialized

        // Static variable
        System.out.println(b);

        // Instance variable
        diffbtwstat obj = new diffbtwstat();
        System.out.println(obj.c);
    }
}