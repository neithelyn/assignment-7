import java.util.*;
import java.util.ArrayList;

public class task15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<long[]> points = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            long x = sc.nextLong();
            points.add(new long[]{x, i + 1});
        }
        points.sort((p, q) -> Long.compare(p[0], q[0]));

        long best = points.get(1)[0] - points.get(0)[0];
        long i1 = points.get(0)[1];
        long i2 = points.get(1)[1];
        for (int i = 1; i < n - 1; i++) {
            long d = points.get(i + 1)[0] - points.get(i)[0];
            if (d < best) {
                best = d;
                i1 = points.get(i)[1];
                i2 = points.get(i + 1)[1];
            }
        }
        System.out.println(best);
        System.out.println(Math.min(i1, i2) + " " + Math.max(i1, i2));
    }
}