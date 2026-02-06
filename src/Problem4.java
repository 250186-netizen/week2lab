import java.util.Scanner;
public class Problem4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = input.nextInt();
        if (age >= 0 && age <= 12) {
            System.out.printf(" Your tip $7");
        }
         else if (age >= 13 && age <= 17) {
            System.out.printf(" Your tip $10");
        }
         else if (age >= 18 && age <= 64) {
            System.out.printf(" Your tip $15");
        } else if (age >= 65) {
            System.out.printf(" Your tip $10");
        } else {
            System.out.print(" please enter real number ");

        }
    }
}