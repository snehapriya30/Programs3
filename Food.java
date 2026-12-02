import java.util.Scanner;
class Food{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Pizza - 200");
        System.out.println("2. Burger - 100");
        System.out.println("3. Sandwich - 80");
        System.out.print("Select food: ");
        int ch = sc.nextInt();
        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();
        int price = 0;
        switch (ch) {
            case 1:
                price = 200;
                break;
            case 2:
                price = 100;
                break;
            case 3:
                price = 80;
                break;
            default:
                System.out.println("Invalid Choice");
                return;
        }
        if (qty <= 0) {
            System.out.println("Invalid Quantity");
            return;
        }
        System.out.println("Total Bill: " + (price * qty));
    }
}