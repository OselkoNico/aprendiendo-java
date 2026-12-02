package mooc;
import java.util.Scanner;

public class CountingToHundred {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numberIn = Integer.parseInt(scanner.nextLine());
        int end = 100;

        for(int i = numberIn; i < end + 1; i++) {
            System.out.println(i);
        }
    }
}
