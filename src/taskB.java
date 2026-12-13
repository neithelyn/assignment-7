import java.util.ArrayList;
import java.util.Scanner;

public class taskB {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        ArrayList<String> a = new ArrayList<>();
        for(int i = 0; i<n;i++){
            String s1 = in.next();
            a.add(s1);
        }
        int counter = 0;
        for(String word : a) {
            if (word.startsWith("A")) {
                counter++;
            }
        }
        System.out.println(counter);
    }
}
