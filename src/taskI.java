import java.util.*;

public class taskI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> a = new ArrayList<>();
        while (sc.hasNextInt()) {
            int x = sc.nextInt();
            if (x == 0) break;
            if (x > 0) a.add(x);
        }
        Collections.reverse(a);
        for (int i = 0; i < a.size(); i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(a.get(i));
        }
    }
}