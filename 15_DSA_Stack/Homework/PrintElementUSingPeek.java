public class PrintElementUSingPeek
{
    int arr[] = new int[5];
    int top = -1;

    void push(int data)
    {
        top++;
        arr[top] = data;
    }

    int peek()
    {
        return arr[top];
    }

    int pop()
    {
        int data = arr[top];
        top--;
        return data;
    }

    public static void main(String[] args)
    {
        PrintElementUSingPeek stack = new PrintElementUSingPeek();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        while (stack.top != -1)
        {
            System.out.println(stack.peek());
            stack.pop();
        }
    }
}