import java.util.Scanner;
public class Problem6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the weight of package ");
        double wop=input.nextDouble();
        double pro= (wop-10)*2+10;
        if (wop<=2){
            System.out.print(" Shipping cost $5.00");
        }
        else if ( wop>2 && wop<=10){
            System.out.print("Shipping cost $10");
        }
        else if ( wop>=10){
            System.out.printf("Shipping cost $%.2f" ,pro);
        }
        else{System.out.print("Nice joke");}
    }

}