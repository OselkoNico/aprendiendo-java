package mooc;
import java.util.Scanner;

public class Counting {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numberIn = Integer.parseInt(scanner.nextLine());
        int start = 0;

        for(int i = start; i < numberIn + 1; i++) {
            System.out.println(i);
        }
    }
}
