public class Stack {

    int size;
    int top;
    int[] stack;

    Stack(int size) {
        this.size = size;
        top = -1;
        stack = new int[size];
    }

    // isEmpty()
    boolean isEmpty() 
    {
        System.out.println("Stack is empty");
        return top == -1;
    }

    // isFull()
    boolean isFull() 
    {
        System.out.println("stack is full");
        return top == size - 1;
    }

    // push()
    void push(int value) 
    {
        if (isFull()) 
        {
            System.out.println("Stack is full");
            return;
        }

        top++;
        stack[top] = value;

        System.out.println(value + " inserted into stack");
    }

    // pop()
    void pop() 
    {
        if (isEmpty()) 
        {
            System.out.println("Stack is empty");
            return;
        }

        System.out.println(stack[top] + " removed from stack");
        top--;
    }
    // top()
    void stackTop() 
    {
    
        if (isEmpty()) 
        {
            System.out.println("Stack is empty");
            return;
        }

    System.out.println("Top element: " + stack[top]);
}

    // peek()
    void peek() 
    {
        if (isEmpty()) 
        {
            System.out.println("Stack is empty");
            return;
        }

        System.out.println("Top element: " + stack[top]);
    }

    // display()
    void display() 
    {
        if (isEmpty()) 
        {
            System.out.println("Stack is empty");
            return;
        }

        for (int i = top; i >= 0; i--) {
            System.out.println(stack[i]);
        }
    }
}
