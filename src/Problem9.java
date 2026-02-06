import java.util.Scanner;
public class Problem9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        for(int i=1; i<=50; i++){
            if(i%3==0 && i%5==0){
                System.out.print(" FizzBuzz ");}
                else if(i%3==0 && i%5!=0 ){System.out.print(" Fizz ");}
                            else if(i%3!=0 && i%5==0 ){System.out.print(" Buzz ");}
                            else{System.out.print(i+" ");}

            }
        }

    }