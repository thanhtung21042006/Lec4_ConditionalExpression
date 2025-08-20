package LEC4_ConditionalExpression;
import java.util.Scanner;
public class AcademicGrading {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Nhập điểm (0-10): ");
            double score = scanner.nextDouble();
            
            if (score < 0 || score > 10) {
                System.out.println("Điểm không hợp lệ.");
            } else if (score >= 9.0) {
                System.out.println("Xuất sắc");
            } else if (score >= 8.0) {
                System.out.println("Giỏi");
            } else if (score >= 6.5) {
                System.out.println("Khá");
            } else if (score >= 5.0) {
                System.out.println("Trung bình");
            } else {
                System.out.println("Yếu");
            }
        }
    }
}