import java.util.Scanner;
public class Problem7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the code: ");
        for (int i = 1; i <= 3; i++) {
            int code = input.nextInt();
            if (code == 1234) {
                System.out.print("Account Granted ");
                break;
            }
            if (i == 3) {
                System.out.print("account locked");
                break;
            }
            if (code != 1234) {
                System.out.print("Try again\n");
            }

        }
    }
}