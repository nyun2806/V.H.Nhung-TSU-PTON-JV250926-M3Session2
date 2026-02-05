import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số nguyên N: ");
        int n = sc.nextInt();

        if (n < 0) {
            n = -n;
        }

        int tong = 0;
        int soBanDau = n;

        while (n > 0) {
            int chuSo = n % 10;
            tong = tong + chuSo;
            n = n / 10;
        }
        System.out.println("Tổng các chữ số là: " + tong);
    }
}