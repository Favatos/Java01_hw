import java.util.*;
import java.util.Scanner;

public class Task3 {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        List<Integer> numbers = new ArrayList<>();

        System.out.println("Введите первое число:");
        numbers.add(scanner.nextInt());

        System.out.println("Введите второе число:");
        numbers.add(scanner.nextInt());

        numbers.sort((a, b) -> a - b);

        for (int i = numbers.get(0); i <= numbers.get(1); i++){
            if (i % 2 != 0) System.out.println(i);
        }
    }
}
