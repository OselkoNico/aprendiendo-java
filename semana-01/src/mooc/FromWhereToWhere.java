package mooc;
import java.util.Scanner;

public class FromWhereToWhere {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Where to?");
        int numberTo = Integer.parseInt(scanner.nextLine());
        System.out.println("Where from?");
        int numberFrom = Integer.parseInt(scanner.nextLine());

        for(int i = numberFrom; i < numberTo + 1; i++) {
            System.out.println(i);
        }
    }
}
