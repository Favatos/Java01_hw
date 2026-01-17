import java.util.Scanner;

public class Task2 {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        String number = "";

        System.out.println("Please enter a six-digit number:");
        while (number.length() < 6 || number.charAt(0) == '0'){
            number = scanner.nextLine();
        }


        StringBuilder sb = new StringBuilder(number);

        char first = sb.charAt(0);
        char second = sb.charAt(1);
        char fifth = sb.charAt(4);
        char last = sb.charAt(5);

        sb.deleteCharAt(0);
        sb.insert(0, last);

        sb.deleteCharAt(5);
        sb.insert(5, first);

        sb.deleteCharAt(1);
        sb.insert(1, fifth);

        sb.deleteCharAt(4);
        sb.insert(4, second);

        System.out.println(sb);
    }
}
