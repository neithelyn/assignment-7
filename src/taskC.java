import java.util.*;

public class taskC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        ArrayList<Integer> a = new ArrayList<>();
        ArrayList<Integer> b = new ArrayList<>();
        for (int i = 0; i < n; i++) a.add(sc.nextInt());
        for (int i = 0; i < m; i++) b.add(sc.nextInt());
        a.addAll(b);
        for (int i = 0; i < a.size(); i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(a.get(i));
        }
    }
}