package mooc;
import java.util.Scanner;

public class SumOfNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int sumOfNumbers = 0;

        while (true) {
            System.out.println("Give a number:");
            int numberIn = Integer.parseInt(scanner.nextLine());

            if (numberIn == 0) {
                break;
            } else {
                sumOfNumbers = sumOfNumbers + numberIn;
            }
        }

        System.out.println("Sum of numbers: " + sumOfNumbers);
    }
}
