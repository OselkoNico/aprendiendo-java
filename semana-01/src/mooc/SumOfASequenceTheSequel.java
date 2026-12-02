package mooc;
import java.util.Scanner;

public class SumOfASequenceTheSequel {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        System.out.println("First number?");
        int numberOne = Integer.parseInt(reader.nextLine());

        System.out.println("Last number?");
        int lastNumber = Integer.parseInt(reader.nextLine());

        int result = 0;

        for(int i = numberOne; i < lastNumber + 1; i++) {
            result += i;
        }

        System.out.println("The sum is: " + result);
    }
}
