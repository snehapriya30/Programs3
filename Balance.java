import java.util.Scanner;
class Balance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter available money: ");
        double money = sc.nextDouble();
        System.out.print("Enter number of products: ");
        int n = sc.nextInt();
        double total = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter product price: ");
            total += sc.nextDouble();
        }
        System.out.println("Total Purchase: " + total);
        System.out.println("Remaining Balance: " + (money - total));
    }
}