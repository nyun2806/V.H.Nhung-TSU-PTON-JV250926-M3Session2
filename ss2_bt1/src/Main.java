import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Mời nhập vào một số nguyên n: ");
        int n = sc.nextInt();

        if (n == 0) {
            System.out.println("Số không phải chẵn cũng không phải lẻ");
        }
        else if (n % 2 == 0) {
            System.out.printf("Số %d là số chẵn", n);
        }
        else {
            System.out.printf("Số %d là số lẻ", n);
        }
    }
}