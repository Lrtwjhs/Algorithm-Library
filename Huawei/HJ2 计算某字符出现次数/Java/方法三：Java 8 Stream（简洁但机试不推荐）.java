import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().toLowerCase();
        char target = sc.nextLine().toLowerCase().charAt(0);

        long count = s.chars().filter(ch -> ch == target).count();
        System.out.println(count);
    }
}