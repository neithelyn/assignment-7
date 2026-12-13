import java.util.*;

public class task13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> a = new ArrayList<>();
        for (int i = 0; i < n; i++) a.add(sc.nextInt());
        Collections.sort(a);

        ArrayList<Integer> result = new ArrayList<>();
        for (int i = 0; i < n; i++) result.add(0);

        int left = 0;
        int right = n - 1;
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                result.set(left, a.get(i));
                left++;
            } else {
                result.set(right, a.get(i));
                right--;
            }
        }
        for (int i = 0; i < result.size(); i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(result.get(i));
        }
    }
}