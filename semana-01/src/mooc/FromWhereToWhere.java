package mooc;
import java.util.Scanner;

public class FromWhereToWhere {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Where to?");
        int numberIn = Integer.parseInt(scanner.nextLine());
        int start = 1;

        for(int i = start; i < numberIn + 1; i++) {
            System.out.println(i);
        }
    }
}
