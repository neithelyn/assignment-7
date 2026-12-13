import java.util.*;

public class tsak12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> odd = new ArrayList<>();
        ArrayList<Integer> even = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (x % 2 != 0) odd.add(x);
            else even.add(x);
        }
        Collections.sort(odd);
        Collections.sort(even, Collections.reverseOrder());
        odd.addAll(even);
        for (int i = 0; i < odd.size(); i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(odd.get(i));
        }
    }
}