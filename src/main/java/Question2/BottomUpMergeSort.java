package Question2;
import java.util.*;
public class BottomUpMergeSort {

     static <K> Queue<K> merge(Queue<K> S1, Queue<K> s2, Comparator<K> comp){
        Queue<K> result= new LinkedList<>();
        //continue to compare and add elements from both queues
        while(!S1.isEmpty() && !s2.isEmpty())
            result.add(comp.compare(S1.peek(), s2.peek())>0?S1.poll():s2.poll());
        //Add rest of elements from eithet queue
         result.addAll(S1);
         result.addAll(s2);
        return result; //rethrn merged queue
    }

    public static <K> void sort (Queue <K> S, Comparator<K> c){
        Queue<Queue<K>> ss =new LinkedList<>();
        //place each element in their own queue
        while(!S.isEmpty()) ss.add(new LinkedList<>(List.of(S.poll())));
        //Continuouslt merge pairs of queues until 1 sorted queue stands
        while(ss.size()>1) ss.add(merge(ss.poll(),ss.poll(),c));
        //move sorted elements back to s
        S.addAll(ss.poll());
    }

    public static void main(String[] a){
        Queue<Integer> s = new LinkedList<>(Arrays.asList(6,7,2,1,4,9,3,5,7));
        sort(s,Integer::compare);//sort
        System.out.println(s);
    }


}
