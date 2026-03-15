
import java.util.*;
public class S1P9 {
    public static void main(String args[]){
        List<Integer> L1 = Arrays.asList(1,2,3,4,5);
        List<Integer> L2 = Arrays.asList(3,4,5,6,7);
        List<Integer> L3 = new ArrayList<>();
        for (Integer i :L1){
            if ( L2.contains(i)){
                if (!L3.contains(i)){
                    L3.add(i);
                }
            }}
        System.out.println(L1);
        System.out.println(L2);
        System.out.println("Common Elements : " + L3);

        //using retainAll() method
        List<Integer> L4 = new ArrayList<>(L1);
        L4.retainAll(L2);
        System.out.println("Using reatainAll() : "+L4);
    }

    
}
