
import java.util.Scanner;

public class RepeatingBreakingAndRemembering {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("Give numbers:");
        int num = scanner.nextInt();

        int sum = 0;
        int count = 0;
        double avg = 0;
        int even = 0;
        int odd = 0;
        
        while (true) {
            
            if (num == -1) {
                break;
            }

            if (num%2 == 0) {
                even += num;
            }

            if (num%2 != 0) {
                odd += num;
            }

            sum += num;
            count++;
        }

        System.out.println("Thx! Bye!");
        System.out.println("Sum: " + sum);
        System.out.println("Numbers: " + count);
        avg = (double) sum/count;
        System.out.println("Average: " + avg);
        System.out.println("Even: " + even);
        System.out.println("Odd: " + odd);
    }
}
