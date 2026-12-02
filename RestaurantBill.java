import java.util.Scanner;
class RestaurantBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total bill: ");
        double bill = sc.nextDouble();
        System.out.print("Enter number of people: ");
        int people = sc.nextInt();
        System.out.println("Each Person Pays: " + bill / people);
    }
}