
public class StackHomeWork
{
    static class Stack
    {
        int size;
        int top;
        int[] stack;

        Stack(int size)
        {
            this.size = size;
            top = -1;
            stack = new int[size];
        }

        boolean isEmpty()
        {
            return top == -1;
        }

        boolean isFull()
        {
            return top == size - 1;
        }

        void push(int value)
        {
            if(isFull())
            {
                System.out.println("Stack is full");
                return;
            }

            top++;
            stack[top] = value;

            System.out.println(value + " is inserted");
        }

        void pop()
        {
            if(isEmpty())
            {
                System.out.println("Stack is empty");
                return;
            }

            System.out.println(stack[top] + " is removed");
            top--;
        }

        void display()
        {
            if(isEmpty())
            {
                System.out.println("Stack is empty");
                return;
            }

            for(int i = top; i >= 0; i--)
            {
                System.out.print(stack[i] + " ");
            }
            System.out.println();
        }


        void printBottomToTop()
        {
            if(isEmpty())
            {
                System.out.println("Stack is empty");
                return;
            }

            for(int i = 0; i<=top; i++)
            {
                System.out.print(stack[i] + " ");
            }
        }
    }

    public static void main(String[] args)
    {
        Stack stack = new Stack(10);

        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        stack.push(6);
        stack.push(7);
        stack.push(8);
        stack.push(9);
        stack.push(10);


        stack.display();

        stack.push(11);// shows stack is full
        stack.display();

        stack.printBottomToTop();


        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.display();

        stack.pop();
        stack.pop();
        stack.pop();


        stack.pop();

        stack.pop();




        


        
    }
}
