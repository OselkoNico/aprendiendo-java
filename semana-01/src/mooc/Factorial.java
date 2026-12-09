package mooc;
import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        System.out.println("Give a number:");
        int numberIn = Integer.parseInt(reader.nextLine());

        int result = 1;

        for(int i = 1; i <= numberIn; i++) {
            result*= i;
        }

        System.out.println("Factorial: " + result);
    }
}
