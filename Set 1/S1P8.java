
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class S1P8 {

    public static void main(String args[]) {
        String[] arr = { "Apple", "Banana", "Apple", "Mango", "Banana" };
        List<String> A1 = Arrays.asList(arr);
        System.out.println(A1);
        HashMap<String, Integer> map = new HashMap<>();
        for (String string : A1) {
            if (map.containsKey(string)) {
                map.put(string, map.get(string) + 1);

            } else {
                map.put(string, 1);
            }
        }
        System.out.println(map);

    }
};
