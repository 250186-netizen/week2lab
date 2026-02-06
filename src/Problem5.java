import java.util.Scanner;
public class Problem5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print(" enter the year ");
        int year = input.nextInt();
        if (((year % 4 == 0) && (year % 100 != 0)) || year % 400 == 0) {
            System.out.print(" the leap year ");
        } else {
            System.out.print("not the leap year ");
        }
    }
}