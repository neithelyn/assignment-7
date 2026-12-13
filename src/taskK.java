import java.util.*;

public class taskK {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] parts = sc.nextLine().trim().split("\\s+");
        ArrayList<Integer> a = new ArrayList<>();
        for (String p : parts) {
            a.add(Integer.parseInt(p));
        }
        Collections.sort(a);
        for (int i = 0; i < a.size(); i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(a.get(i));
        }
    }
}