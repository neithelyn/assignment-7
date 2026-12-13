import java.util.*;

public class taskF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> a = new ArrayList<>();
        for (int i = 0; i < n; i++) a.add(sc.nextInt());
        Collections.reverse(a);
        for (int i = 0; i < a.size(); i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(a.get(i));
        }
    }
}