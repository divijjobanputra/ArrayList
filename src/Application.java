import com.sun.jdi.Value;

import java.util.ArrayList;

public class Application {
    public static void main(String[] args) {
        //wrapper class
        Integer number = Integer.valueOf(10);
        System.out.println(number);

        Float f = Float.valueOf(10.5f);
        System.out.println(f);

        //ArrayList

        //int[] numbers = new int[10];
        //size is fixed
        //cannot go beyond size

        //ArrayList is dynamic sized
        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        System.out.println(list);   //prints whole arraylist
        System.out.println(list.get(0));    //prints 0 index value

        //access through for loop
        for(int num : list){
            System.out.println(num);
        }

        for(int i=0;i<list.size();i++){
            System.out.println(list.get(i));
        }

        //add at specific index
        list.add(2, 10);
        System.out.println(list);

        //modify at specific index
        list.set(3,100);
        System.out.println(list);

        //remove at specific index
        list.remove(2);
        System.out.println(list);

        //remove specific value without index
        list.remove(Integer.valueOf(100));
        System.out.println(list);

        //check if element exists
        boolean ans = list.contains(Integer.valueOf(4));
        System.out.println(ans);

        //if we don't specify any class we can put anything in ArrayList
        ArrayList list2 = new ArrayList();
        list2.add(18);
        list2.add("Virat Kohli");
        list2.add(60.00);
        System.out.println(list2);
        System.out.println(list2.size());
    }
}
