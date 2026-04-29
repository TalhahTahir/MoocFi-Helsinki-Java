
import java.util.Scanner;

public class AverageOfPositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        int count = 0;
        while (true) {
            int num = scanner.nextInt();

            if (num == 0) {
                break;
            } else if (num>0) {
                sum += num;
                count++;
            }
        }
        if (count == 0) {
            System.out.println("Cannot calculate the average");
        } else {
            double avg = (double) sum / count;
            System.out.println(avg);
        }
    }
}
