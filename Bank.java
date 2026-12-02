import java.util.Scanner;
class BankBalance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter principal: ");
        double p = sc.nextDouble();
        System.out.print("Enter annual interest rate: ");
        double r = sc.nextDouble();
        System.out.print("Enter years: ");
        int t = sc.nextInt();
        double interest = p * r * t / 100;
        double balance = p + interest;
        System.out.println("Interest: " + interest);
        System.out.println("Final Balance: " + balance);
    }
}