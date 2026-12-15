package mooc;
import java.util.Scanner;

public class RepeatingBreakingAndRemembering {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        System.out.println("Give numbers:");
        int sumOfNumbers = 0;
        int count = 0;
        int oddNumber = 0;
        int evenNumber = 0;

        while(true) {
            int numberIn = Integer.parseInt(reader.nextLine());

            if(numberIn == -1) {
                System.out.println("Thx! Bye!");
                System.out.println("Sum: " + sumOfNumbers);
                System.out.println("Numbers: " + count);
                System.out.println("Average: " + ((double) sumOfNumbers / count));
                System.out.println("Even: " + evenNumber);
                System.out.println("Odd: " + oddNumber);
                break;
            } else {
                sumOfNumbers += numberIn;
                count++;

                if((numberIn % 2) == 0) {
                    evenNumber++;
                } else {
                    oddNumber++;
                }
            }
        }
    }
}
