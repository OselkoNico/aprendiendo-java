package mooc;
import java.util.Scanner;

public class NumberOfNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

         int numberCount = 0;

         while (true) {
             System.out.println("Give a number;");
             int numberIn = Integer.parseInt(scanner.nextLine());

             if (numberIn == 0) {
                 break;
             } else {
                 numberCount = numberCount + 1;
                 continue;
             }
         }

        System.out.println("Number of numbers: " + numberCount);
    }
}
