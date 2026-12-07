import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();                  // 第一行，可能含空格
        char c = sc.nextLine().charAt(0);          // 第二行，单个字符

        char target = Character.toLowerCase(c);
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (Character.toLowerCase(s.charAt(i)) == target) {
                count++;
            }
        }
        System.out.println(count);
    }
}