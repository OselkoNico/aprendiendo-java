package mooc;
import java.util.Scanner;

public class RepeatingBreakingAndRemembering {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        System.out.println("Give numbers:");

        while(true) {
            int numberIn = Integer.parseInt(reader.nextLine());

            if(numberIn == -1) {
                System.out.println("Thx! Bye!");
                break;
            }
        }

    }
}
