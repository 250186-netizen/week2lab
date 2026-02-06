import java.util.Scanner;

public class Problem10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter the number of years: ");
        int pop = input.nextInt();
        double oldb = 1000;
        double totp;
        for (int i = 1; i <=pop; i++) {
            totp =oldb+(oldb*0.05) ;
            System.out.print("\n year " +i);
            System.out.printf(" %.2f" ,totp);
            oldb=totp;
        }
    }
}