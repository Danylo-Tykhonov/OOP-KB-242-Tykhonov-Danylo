import java.util.Scanner;

public class task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long sum = 0;
        int count = 0;

        while (true) {
            int x = sc.nextInt();
            if (x == 0) break;
            sum += x;
            count++;
        }

        System.out.println(sum / count);
    }
}