
import java.util.Collections;
import java.util.Arrays;
import java.util.List;
public class S1P6{

    public static void main(String args[]){
       Integer[] arr = {1,2,3,4,5,6,7,8,9};
       List<Integer> A1 = Arrays.asList(arr);
       System.out.println(A1);
       Collections.reverse(A1);
       System.out.println("After Reversal " + A1);
     
    }
};
