package LEC4_ConditionalExpression;
import java.util.Scanner;
public class TriangleClassifier {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập cạnh 1: ");
        double a = scanner.nextDouble();
        System.out.print("Nhập cạnh 2: ");
        double b = scanner.nextDouble();
        System.out.print("Nhập cạnh 3: ");
        double c = scanner.nextDouble();

        if (a + b > c && a + c > b && b + c > a) {
            if (a == b && b == c) {
                System.out.println("Tam giác đều");
            } else if (a == b || a == c || b == c) {
                System.out.println("Tam giác cân");
            } else {
                System.out.println("Tam giác thường");
            }
        } else {
            System.out.println("Không phải tam giác hợp lệ");
        }
        scanner.close();
    }
}
