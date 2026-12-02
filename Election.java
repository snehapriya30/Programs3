import java.util.Scanner;

class ShippingCharge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter parcel weight: ");
        double w = sc.nextDouble();

        if (w <= 0)
            System.out.println("Invalid Weight");
        else if (w <= 1)
            System.out.println("Shipping Charge: 50");
        else if (w <= 5)
            System.out.println("Shipping Charge: 100");
        else if (w <= 10)
            System.out.println("Shipping Charge: 200");
        else
            System.out.println("Shipping Charge: 300");
    }
}