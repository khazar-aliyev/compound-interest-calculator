import java.util.Scanner;
public class Khazar {
    public static void main(String[] args){
        Scanner scanner  = new Scanner(System.in);
        System.out.print("Enter the principial amount: ");
        double p = scanner.nextDouble();
        System.out.print("Enter the interest rate (in %): ");
        double r = scanner.nextDouble();
        System.out.print("Enter the # of times compounded per year: ");
        double n = scanner.nextDouble();
        System.out.print("Enter the # of years: ");
        double t = scanner.nextDouble();
        double a = p*Math.pow(1+(r/100)/n,n*t);
        System.out.printf("Amount after %.1f years is %.2f",t,a);
        scanner.close();





    }
}
