
import java.util.Scanner;

public class FromWhereToWhere {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Where to? ");
        int p1 = scanner.nextInt();

        System.out.println("Where from? ");
        int p2 = scanner.nextInt();

        for (int i = p2; i <= p1; i++) {
            System.out.println(i);
        }
    }
}
