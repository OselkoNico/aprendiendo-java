package mooc;
import java.util.Scanner;

public class NumberAndSumOfNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int sumOfNumbers = 0;
        int numberOfNumbers = 0;

        while (true) {
            System.out.println("Give me a number:");
            int numberIn = Integer.parseInt(scanner.nextLine());

            if (numberIn == 0) {
                break;
            } else {
                sumOfNumbers = sumOfNumbers + numberIn;
                numberOfNumbers = numberOfNumbers + 1;
                continue;
            }
        }

        System.out.println("Number of numbers: " + numberOfNumbers);
        System.out.println("Sum of the numbers: " + sumOfNumbers);
    }
}
