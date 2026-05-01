
import java.util.Scanner;

public class Factorial {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Give a number: ");
        int num = scanner.nextInt();

        int i = 1;
        int factorial = 1;

        while (i <= num) {
            factorial *= i;
            i++;
        }
        System.out.println("Factorial: " + factorial);
    }
}
