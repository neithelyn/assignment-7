import java.util.*;

public class taskD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Double> a = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            a.add(Double.parseDouble(sc.next()));
        }
        int count = 0;
        double sum = 0;
        for (double x : a) {
            if (x < 0) {
                count++;
                sum += x;
            }
        }
        System.out.printf(Locale.US, "%d %.2f%n", count, sum);
    }
}