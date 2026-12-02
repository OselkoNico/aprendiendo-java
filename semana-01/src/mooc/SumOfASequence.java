package mooc;
import java.util.Scanner;

public class SumOfASequence {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        System.out.println("Last number?");
        int numberIn = Integer.parseInt(reader.nextLine());

        int result = 0;

        for(int i = 0; i < numberIn + 1; i++) {
            result += i;
        }

        System.out.println("The sum is " + result);
    }
}
