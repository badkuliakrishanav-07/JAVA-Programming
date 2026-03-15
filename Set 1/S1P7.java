
import java.util.Collections;
import java.util.Arrays;
import java.util.List;
public class S1P7{

    public static void main(String args[]){
       Integer[] arr = {1,2,6,4,55,7,8,9,1,0};
       List<Integer> A1 = Arrays.asList(arr);
       System.out.println(A1);
       Collections.sort(A1);
       System.out.println("After sorting " + A1);
       Collections.sort(A1,Collections.reverseOrder());
       System.out.println("After Reversal " + A1);


     
    }
};
