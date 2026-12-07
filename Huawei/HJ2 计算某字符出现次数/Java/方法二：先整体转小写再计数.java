import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().toLowerCase();
        char target = sc.nextLine().toLowerCase().charAt(0);

        int count = 0;
        for (char ch : s.toCharArray()) {
            if (ch == target) count++;
        }
        System.out.println(count);
    }
}