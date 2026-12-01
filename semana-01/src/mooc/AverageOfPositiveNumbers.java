package mooc;
import java.util.Scanner;

public class AverageOfPositiveNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int sumOfNumbers = 0;
        int numberOfNumbers = 0;

        while (true) {
            System.out.println("Give a number:");
            int numberIn = Integer.parseInt(scanner.nextLine());

            if (numberOfNumbers == 0) {
                System.out.println("Cannot calculate the average");
            } else {
                double result = (double) sumOfNumbers / numberOfNumbers;
                System.out.println(result);
            }
        }
    }
}
