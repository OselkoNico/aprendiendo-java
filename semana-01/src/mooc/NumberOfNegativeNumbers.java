package mooc;
import java.util.Scanner;

public class NumberOfNegativeNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numberOfNumbers = 0;

        while (true) {
            System.out.println("Give a number:");
            int numberIn = Integer.parseInt(scanner.nextLine());

            if (numberIn == 0) {
                break;
            }

            if (numberIn < 0) {
                numberOfNumbers = numberOfNumbers + 1;
                continue;
            }
        }

        System.out.println("Number of negative numbers :" + numberOfNumbers);
    }
}
