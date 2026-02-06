import java.util.Scanner;
public class Problem1 {
    public static void main(String[] args){
        Scanner input= new Scanner(System.in);
        System.out.println("how many cappuccinos you buy? ");
        int capp=input.nextInt();
        System.out.println(" how many muffins ? ");
        int muff=input.nextInt();
        double tax= (((capp*4.5)+muff*3)*8)/100;
        double sum= tax+capp*4.5+muff*3+5;
        System.out.printf(" total sum will be $%.2f" ,sum);


    }
}