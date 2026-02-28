import java.util.Scanner;

public class task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int h = sc.nextInt();

        int days = 0;
        int pos = 0;

        while (true) {
            days++;
            pos += a;
            if (pos >= h) break;
            pos -= b;
        }

        System.out.println(days);
    }
}