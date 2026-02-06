import java.util.Scanner;
public class Problem2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print(" Enter the distance of trip: ");
        double dist= input.nextDouble();
        double fnd=((dist)/100)*8.5;
        double totalsum=12500*fnd;
        System.out.println(" Distance "+ dist);
        System.out.println("Fuel needed " + fnd);
        System.out.printf(" Total cost of trip %,.2f sums\n" , totalsum);

    }
}