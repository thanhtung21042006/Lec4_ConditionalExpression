package LEC4_ConditionalExpression;
import java.util.Scanner;
public class QuadrantDetermination {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập x: ");
        double x = scanner.nextDouble();
        System.out.print("Nhập y: ");
        double y = scanner.nextDouble();

        if (x > 0 && y > 0)
            System.out.println("Góc phần tư thứ 1");
        else if (x < 0 && y > 0)
            System.out.println("Góc phần tư thứ 2");
        else if (x < 0 && y < 0)
            System.out.println("Góc phần tư thứ 3");
        else if (x > 0 && y < 0)
            System.out.println("Góc phần tư thứ 4");
        else
            System.out.println("Nằm trên trục tọa độ");
        scanner.close();
    }
}
