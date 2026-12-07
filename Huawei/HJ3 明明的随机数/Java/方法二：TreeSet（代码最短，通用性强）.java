import java.util.Scanner;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextInt()) {
            int n = sc.nextInt();
            TreeSet<Integer> set = new TreeSet<>();  // 自动去重 + 升序

            for (int i = 0; i < n; i++) {
                set.add(sc.nextInt());
            }

            StringBuilder sb = new StringBuilder();
            for (int x : set) {
                sb.append(x).append('\n');
            }
            System.out.print(sb);
        }
    }
}