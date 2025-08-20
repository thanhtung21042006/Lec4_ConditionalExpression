package LEC4_ConditionalExpression;
import java.util.Scanner;
public class LeapYearChecker {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập năm: ");
        int year = scanner.nextInt();
        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        if (isLeap)
            System.out.println(year + " là năm nhuận.");
        else
            System.out.println(year + " không phải năm nhuận.");
    }
}