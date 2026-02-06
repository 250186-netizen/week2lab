import java.util.Scanner;
public class Problem8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter the population of city: ");
        int pop = input.nextInt();
        int totp;
        totp=pop;
        for (int i = 1; i <16; i++) {
            totp = (int) (1.05*totp);
            System.out.println(" year " + i + ": " + totp);
            if (totp >= 2 * pop) {
                System.out.println("it takes " + i + " years to double");
                break;
            }


        }
    }
}
