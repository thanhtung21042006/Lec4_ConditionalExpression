package LEC4_ConditionalExpression;
import java.util.Scanner;
public class DayoftheWeek {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Nhập số (1-7): ");
            int d = scanner.nextInt();
            String day;
            switch (d) {
                case 1 : day = "Chủ Nhật";
                case 2 : day = "Thứ Hai";
                case 3 : day = "Thứ Ba";
                case 4 : day = "Thứ Tư";
                case 5 : day = "Thứ Năm";
                case 6 : day = "Thứ Sáu";
                case 7 : day = "Thứ Bảy";
                default : day = "Số không hợp lệ";
            }
            System.out.println(day);
        }
    }
}
