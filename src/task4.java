import java.util.Scanner;

public class task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine();

        if (n < 0) {
            System.out.println("Error");
            return;
        }
        if (n == 0) {
            System.out.println("No one to meet");
            return;
        }

        for (int i = 0; i < n; i++) {
            String name = sc.nextLine();
            System.out.println("Hello, " + name);
        }
    }
}