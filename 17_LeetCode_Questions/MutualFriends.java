import java.util.ArrayList;

public class MutualFriends
{
    public static void main(String[] args) 
    {
        ArrayList<String> list1 = new ArrayList<String>();
        ArrayList<String> list2 = new ArrayList<String>();


        list1.add("Mahesh");
        list1.add("Vishwa");
        list1.add("Shreedhar");
        list1.add("Prateek");
        list1.add("Sunil");
        System.out.println(list1);


        list2.add("Keerthana");
        list2.add("sunny leone");
        list2.add("Shreedhar");
        list2.add("Prateek");
        list2.add("Katrina");
        System.out.println(list2);


        ArrayList<String> mutualDosths = getMutaualFriends(list1,list2);
        System.out.println(mutualDosths);

        
    }


    public static ArrayList<String> getMutaualFriends(ArrayList<String> friendlist1, 
        ArrayList<String> friendlist2 )
    {
        ArrayList<String> mutualDosths = new ArrayList<>();
        return mutualDosths;

    }

}