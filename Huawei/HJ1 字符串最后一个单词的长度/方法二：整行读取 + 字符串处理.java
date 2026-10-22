import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) return;
        String s = sc.nextLine().trim();  // 去掉首尾空格
        if (s.isEmpty()) {
            System.out.println(0);
            return;
        }
        // 从后往前找第一个空格
        int idx = s.lastIndexOf(' ');
        // idx == -1 表示整个字符串就是一个单词
        System.out.println(s.length() - idx - 1);
    }
}