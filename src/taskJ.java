import java.util.*;

public class taskJ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<String> words = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String w = sc.next();
            if (w.length() >= 4) {
                words.add(w);
            }
        }
        Collections.sort(words);
        for (int i = 0; i < words.size(); i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(words.get(i));
        }
    }
}