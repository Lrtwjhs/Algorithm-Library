import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 多组输入：直到 EOF
        while (sc.hasNextInt()) {
            int n = sc.nextInt();
            boolean[] bucket = new boolean[1001];  // 下标 1~1000

            for (int i = 0; i < n; i++) {
                bucket[sc.nextInt()] = true;       // 标记 + 自动去重
            }

            // 从 1 到 1000 顺序输出（天然有序）
            StringBuilder sb = new StringBuilder();
            for (int i = 1; i <= 1000; i++) {
                if (bucket[i]) {
                    sb.append(i).append('\n');
                }
            }
            System.out.print(sb);
        }
    }
}