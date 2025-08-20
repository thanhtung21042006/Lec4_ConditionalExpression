package LEC4_ConditionalExpression;
import java.util.Scanner;
public class AbsoluteValuewithTernaryOperator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số: ");
        double n = scanner.nextDouble();
        double abs = (n >= 0) ? n : -n;
        System.out.println("Giá trị tuyệt đối = " + abs);
        scanner.close();
    }
}
