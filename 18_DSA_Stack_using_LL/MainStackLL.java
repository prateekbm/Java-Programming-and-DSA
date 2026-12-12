public class MainStackLL {

    public static void main(String[] args) {

        StackLL stack = new StackLL();

        System.out.println("-------------");
        System.out.println("Initially");
        System.out.println("-------------");

        stack.display();

        System.out.println();
        System.out.println("Is Empty : " + stack.isEmpty());

        // Push operation
        System.out.println("\n-------------");
        System.out.println("Push Operation");
        System.out.println("-------------");

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        stack.display();

        // Peek operation
        System.out.println("\nTop Element : " + stack.peek());

        // Peek at position
        System.out.println("Element at Position 2 : "
                + stack.peekAtPosition(2));

        // Pop operation
        System.out.println("\n-------------");
        System.out.println("Pop Operation");
        System.out.println("-------------");

        System.out.println("Popped Element : " + stack.pop());

        stack.display();

        // Size
        System.out.println("\nStack Size : " + stack.getSize());

        // Check empty
        System.out.println("Is Empty : " + stack.isEmpty());
    }
}
