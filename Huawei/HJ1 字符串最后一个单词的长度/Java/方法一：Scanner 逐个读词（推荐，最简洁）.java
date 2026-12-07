import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String lastWord = "";
        // next() 会自动跳过所有空白字符（空格、Tab、换行）
        while (sc.hasNext()) {
            lastWord = sc.next();
        }
        System.out.println(lastWord.length());
    }
}