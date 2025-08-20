package LEC4_ConditionalExpression;
import java.util.Scanner;
public class AgeGroupCategorization {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập tuổi: ");
        int age = scanner.nextInt();
        if (age < 0) {
            System.out.println("Tuổi không hợp lệ.");
        } else if (age <= 12) {
            System.out.println("Trẻ em");
        } else if (age <= 19) {
            System.out.println("Thanh thiếu niên");
        } else if (age <= 59) {
            System.out.println("Người trưởng thành");
        } else {
            System.out.println("Người cao tuổi");
        }
    }
}
