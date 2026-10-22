import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        int end = s.length() - 1;
        // 1. 跳过末尾空格
        while (end >= 0 && s.charAt(end) == ' ') end--;

        int count = 0;
        // 2. 从末尾开始数非空格字符
        while (end >= 0 && s.charAt(end) != ' ') {
            count++;
            end--;
        }
        System.out.println(count);
    }
}