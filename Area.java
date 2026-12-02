import java.util.Scanner;

class Area {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Square");
        System.out.println("2. Circle");
        System.out.println("3. Rectangle");
        System.out.println("4. Trapezium");

        System.out.print("Enter choice: ");
        int ch = sc.nextInt();

        double area = 0;

        switch (ch) {
            case 1:
                System.out.print("Enter side: ");
                double s = sc.nextDouble();
                area = s * s;
                break;

            case 2:
                System.out.print("Enter radius: ");
                double r = sc.nextDouble();
                area = 3.14 * r * r;
                break;

            case 3:
                System.out.print("Enter length and breadth: ");
                double l = sc.nextDouble();
                double b = sc.nextDouble();
                area = l * b;
                break;

            case 4:
                System.out.print("Enter parallel sides and height: ");
                double a = sc.nextDouble();
                double c = sc.nextDouble();
                double h = sc.nextDouble();
                area = 0.5 * (a + c) * h;
                break;

            default:
                System.out.println("Invalid Choice");
                return;
        }

        System.out.println("Area: " + area);
    }
}