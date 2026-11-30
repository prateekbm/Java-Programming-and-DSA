
public class NestedifElse {
    public static void main(String[] args) {

        int age = 25;
        boolean medicalfit = true;
        boolean physicalfit = true;

        if (age >= 18) {
            if (medicalfit) {
                if (physicalfit) {
                    System.out.println("SELECTED");
                } else {
                    System.out.println("not physically fit");
                }
            } else {
                System.out.println("not medically fit");
            }
        } else {
            System.out.println("age is not satisfied");
        }
    }
}
