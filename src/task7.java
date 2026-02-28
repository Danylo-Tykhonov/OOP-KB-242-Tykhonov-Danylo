import java.util.Scanner;

public class task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int max = sc.nextInt();
        while (max == 0) {
            max = sc.nextInt();
        }

        while (true) {
            int x = sc.nextInt();
            if (x == 0) break;
            if (x > max) max = x;
        }

        System.out.println(max);
    }
}