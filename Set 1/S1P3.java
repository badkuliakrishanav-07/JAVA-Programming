import java.util.ArrayList;
import java.util.Scanner;
public class S1P3 {
    public static void main(String args[]){
        ArrayList <String> num = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        for(int i = 0 ; i < 5 ; i++){
            System.out.println("Enter the Stirng at index "+ i + " :");
           String x;
            x = sc.next();
            num.add(i, x);
        }
        sc.close();
        System.out.println(num.contains("Apple"));

    }
    
}
