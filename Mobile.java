import java.util.Scanner;

class Mobile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Plan 199");
        System.out.println("2. Plan 299");
        System.out.println("3. Plan 399");

        System.out.print("Select plan: ");
        int choice = sc.nextInt();

        double amount = 0;

        switch (choice) {
            case 1:
                amount = 199;
                break;
            case 2:
                amount = 299;
                break;
            case 3:
                amount = 399;
                break;
            default:
                System.out.println("Invalid Choice");
                return;
        }

        double tax = amount * 18 / 100;

        System.out.println("Tax: " + tax);
        System.out.println("Final Amount: " + (amount + tax));
    }
}