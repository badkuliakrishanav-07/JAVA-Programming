import java.util.ArrayList;
import java.util.Scanner;
public class S1P2 {
    public static void main(String args[]){
        ArrayList <Integer> num = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        for(int i = 0 ; i < 5 ; i++){
            System.out.println("Enter the number at index "+ i + " :");
            int x;
            x = sc.nextInt();
            num.add(i, x);
        }
        sc.close();
        
        num.removeIf(n -> n == 4);
        System.out.println(num);

    }
    
}
