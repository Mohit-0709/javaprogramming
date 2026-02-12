import java.util.ArrayList;
import java.util.Collections;
public class Arraylist {
    public static void main(String args[]){
      ArrayList<Integer> list = new ArrayList<>();

      list.add(1);//O(n)
      list.add(2);
      list.add(3);
      list.add(4);
      list.add(1,7); //adding element 7 at index 1 -> O(N)
      System.out.println(list);
      
      //get operation O(N)
    //   int element = list.get(3);
    //   System.out.println(element);

    //delete O(N)
    // list.remove(2);
    // System.out.println(list);

    //set element at index O(N)
    // list.set(2,10);
    // System.out.println(list);

    //contains O(N)
    // System.out.println(list.contains(3));
    // System.out.println(list.contains(12));
    // }

    //for finding length
    // int len = list.size();

    // //printing the array list
    // for(int i=0 ; i<list.size() ; i++){
    //     System.out.print(list.get(i)+" ");
    // }
    // System.out.println();
    // //for sorting
    // Collections.sort(list);//asscending order sort

    //  for(int i=0 ; i<list.size() ; i++){
    //     System.out.print(list.get(i)+" ");
    // }
    // System.out.println();

    // Collections.sort(list, Collections.reverseOrder()); //sort in descending order
    // //this is comparator which are the functions that defines the logic of the function

    //2d arraylist
    ArrayList<ArrayList<Integer>> newList = new ArrayList<>();
    ArrayList<Integer> l1 = new ArrayList<>();
    l1.add(1) ; l1.add(2);
    newList.add(l1);
    ArrayList<Integer> l2 = new ArrayList<>();
    l2.add(3) ; l2.add(4);
    newList.add(l2);
    //System.out.println(newList);
    for(int i = 0 ; i<newList.size() ; i++){
      ArrayList<Integer> currList = newList.get(i);
        for(int j=0 ; j<currList.size() ; j++){
          System.out.print(currList.get(j)+" ");
        }System.out.println();
    }
}}
