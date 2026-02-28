import java.util.Scanner;

public class task9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double d = b * b - 4 * a * c;

        if (d < 0) {
            System.out.println("no roots");
            return;
        }

        if (d == 0) {
            double x = (-b) / (2 * a);
            System.out.println(x);
            return;
        }

        double sqrtD = Math.sqrt(d);
        double x1 = (-b - sqrtD) / (2 * a);
        double x2 = (-b + sqrtD) / (2 * a);

        if (x1 > x2) {
            double t = x1;
            x1 = x2;
            x2 = t;
        }

        System.out.println(x1 + " " + x2);
    }
}