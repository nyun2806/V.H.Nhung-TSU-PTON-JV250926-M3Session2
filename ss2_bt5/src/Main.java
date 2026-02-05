import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

        System.out.print("Mời bạn nhập tháng (1-12): ");
        int thang = sc.nextInt();

        switch (thang) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println("Tháng " + thang + " có 31 ngày.");
                break;

            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println("Tháng " + thang + " có 30 ngày.");
                break;

            case 2:
                System.out.println("Tháng " + thang + " có 28 hoặc 29 ngày.");
                break;

            default:
                System.out.println("Tháng không hợp lệ.");
        }
    }
}