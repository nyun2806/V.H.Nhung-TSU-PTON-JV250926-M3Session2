import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập một số nguyên dương N: ");
        int N = sc.nextInt();

        if (N <= 0) {
            System.out.println("Số nhập vào không hợp lệ.");
        } else {
            int sum = 0;
            for (int i = 1; i <= N; i++) {
                sum += i;
            }

            System.out.printf("Tổng các số từ 1 đến %d là: %d%n", N, sum);
        }

        sc.close();
    }
}