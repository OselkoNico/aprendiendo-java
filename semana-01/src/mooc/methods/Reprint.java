package mooc.methods;
import java.util.Scanner;

public class Reprint {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        System.out.println("How many times?");
        int howMany = Integer.parseInt(reader.nextLine());
        int count = 0;

        while (count < howMany) {
            printText();
            count++;
        }
    }

    public static void printText() {
        System.out.println("In a hole in the ground there lived a method");
    }
}
