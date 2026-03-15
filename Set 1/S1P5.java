
import java.util.Collections;
import java.util.Arrays;
import java.util.List;
public class S1P5 {

    public static void main(String args[]){
       Integer[] arr = {1,2,3,4,5,6,7,8,9};
       List<Integer> A1 = Arrays.asList(arr);
       System.out.println(A1);
       int max = Collections.max(A1);
       int min = Collections.min(A1);
       System.out.println("Maximum number is: " + max);
       System.out.println("Minimum number is: " + min);
     
    }
};
