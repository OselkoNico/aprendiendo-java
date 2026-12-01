package mooc;
import java.util.Scanner;

public class AverageOfNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numberOfNumbers = 0;
        int sumOfNumbers = 0;

        while (true) {
            System.out.println("Give a number:");
            int numberIn = Integer.parseInt(scanner.nextLine());

            if (numberIn == 0) {
                break;
            }

            /* else {
                numberOfNumbers = numberOfNumbers + 1;
                sumOfNumbers = sumOfNumbers + numberIn;
                continue;
            } */

            numberOfNumbers++;
            sumOfNumbers += numberIn;
        }

        System.out.println("Average of the numbers: " + ((double) sumOfNumbers / numberOfNumbers));
    }
}
