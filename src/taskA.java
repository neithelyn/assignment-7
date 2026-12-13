import java.util.ArrayList;
import java.util.Scanner;

public class taskA {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        ArrayList<Integer> a = new ArrayList<>();
        for(int i = 0; i<n; i++){
            int n1 = in.nextInt();
            a.add(n1);
        }
        for(int i = 0; i<a.size(); i++){
            if(a.get(i)< 0){
                a.set(i, 0);
            }
            System.out.print(a.get(i) + " ");
        }
    }
}
