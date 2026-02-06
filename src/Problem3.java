import java.util.Scanner;
public class Problem3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter the number of seconds ");
        int sec=input.nextInt();
        int minutes= (sec/60)%60;
        int hours= (sec/60)/60;
        int secr=sec%60;
        System.out.printf(" %d hours %2$d minutes %3$d seconds" ,hours, minutes, secr);

    }
}