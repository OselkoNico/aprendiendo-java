package mooc.methods;
import java.util.Scanner;

public class FromOneToParameter {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        System.out.println("Give me a number:");
        printUntilNumber(5);
    }

    public static void printUntilNumber(int number) {
        int i = 0;
        while (i < number) {
            System.out.println(i + 1);
            i++;
        }
    }
}
