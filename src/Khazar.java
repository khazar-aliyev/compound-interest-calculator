import java.util.Scanner;
public class Khazar {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("______________");
        System.out.println("Hello tou your bank account");
        System.out.println("______________");
        System.out.println("Enter your pinkod ");
        int a = scanner.nextInt();
        if(a!=5608){
            System.out.println("You are wrong. You are banned");
        }
        else{
            System.out.println("Hello Khazar");
            System.out.println("Our services are listed below");
            System.out.println("1. View Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Savings Goal Projection");
            System.out.println("5. Exit");
            System.out.print("Choose between 1 and 5 ");
            int b = scanner.nextInt();
            if(b==1){
                System.out.println("Your balance is 123.67$");
            } else if (b==2) {
                System.out.println("Your deposit money is 42$");
            } else if (b==3) {
                System.out.println("Your Withdraw money is 5$");
            } else if (b==4) {
                System.out.println("You do not have any goal shut your bitch ass up");


            } else if (b==5) {
                System.out.println("Have a good day sir");

            }
        }
    }
}