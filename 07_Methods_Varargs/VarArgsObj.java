//Pass different data types together using object
public class VarArgsObj 
{
    static void show(Object...obj)
    {
        /*for(Object m : obj)
        {
            System.out.println(m);
        }*/

        for(int i=0; i<obj.length; i++)
        {
            System.out.println(obj[i]);

        }

    }
    public static void main(String[] args) 
    {
        show(101, "Rahul", 92.5, true, 'A');
    }
}






/*public class VarArgsObj {
    static void show(Object... obj) {
        int i = 0;

        if (obj.length == 0) {
            return;
        }

        do {
            System.out.println(obj[i]);
            i++;
        } while (i < obj.length);
    }

    public static void main(String[] args) {
        show(101, "Rahul", 92.5, true, 'A');
    }
}*/