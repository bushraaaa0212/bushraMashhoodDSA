import java.util.*;
public class twoD_List
{
    public static void main(String[] args) {
        List<List<Integer>> ll=new ArrayList<>();
        ll.add(new ArrayList<>());
        ll.add(new ArrayList<>());
        ll.add(new ArrayList<>());
        ll.get(1).add(2);
        ll.get(2).add(9);

    }
}
