public class QueueArray {

    int size;
    int front;
    int rear;
    int[] queue;

    // Constructor
    QueueArray(int size) {
        this.size = size;
        queue = new int[size];
        front = -1;
        rear = -1;
    }

    // Enqueue
    public void enqueue(int value) {

        if (isFull()) {
            System.out.println("Queue is Full");
            return;
        }

        rear++;
        queue[rear] = value;

        System.out.println(value + " Inserted");
    }

    // Dequeue
    public int dequeue() {

        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return -1;
        }

        front++;
        return queue[front];
    }

    // Check Empty
    public boolean isEmpty() {
        return front == rear;
    }

    // Check Full
    public boolean isFull() {
        return rear == size - 1;
    }

    // First Element
    public int first() {

        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return -1;
        }

        return queue[front + 1];
    }

    // Last Element
    public int last() {

        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return -1;
        }

        return queue[rear];
    }

    // Display
    public void display() {

        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return;
        }

        System.out.println("Front");

        for (int i = front + 1; i <= rear; i++) {
            System.out.println(queue[i]);
            System.out.println("-------");
        }

        System.out.println("Rear");
    }

    // Main Method
    public static void main(String[] args) {

        QueueArray queue = new QueueArray(5);

        // Initially
        System.out.println("\n----- Initially -----");
        queue.display();
        System.out.println("Is Empty : " + queue.isEmpty());

        // Enqueue Operation
        System.out.println("\n----- Enqueue Operation -----");

        queue.enqueue(10);
        queue.display();

        queue.enqueue(20);
        queue.display();

        queue.enqueue(30);
        queue.display();

        queue.enqueue(40);
        queue.display();

        // First Element
        System.out.println("\n----- First Element -----");
        System.out.println("First Element : " + queue.first());

        // Last Element
        System.out.println("\n----- Last Element -----");
        System.out.println("Last Element : " + queue.last());

        // Dequeue Operation
        System.out.println("\n----- Dequeue Operation -----");

        System.out.println("Deleted Element : " + queue.dequeue());
        queue.display();

        System.out.println("Deleted Element : " + queue.dequeue());
        queue.display();

        // Final Details
        System.out.println("\n----- Final Details -----");

        System.out.println("First Element : " + queue.first());
        System.out.println("Last Element : " + queue.last());
        System.out.println("Is Empty : " + queue.isEmpty());
        System.out.println("Is Full : " + queue.isFull());

        System.out.println("\nFinal Queue:");
        queue.display();
    }
}
