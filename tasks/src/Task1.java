import java.util.Scanner;

public class Task1 {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите сумму банковского вкалада:");
        int sum = scanner.nextInt();

        System.out.println("Введите процентную ставку:");
        int percent = scanner.nextInt();

        int income = sum / 100 * percent;

        System.out.printf("Вы получите %d руб%n", income);
    }
}
