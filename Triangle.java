import java.util.Scanner;

class Triangle{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter three angles: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a > 0 && b > 0 && c > 0 && a + b + c == 180) {
            if (a == 90 || b == 90 || c == 90)
                System.out.println("Right Angled Triangle");
            else if (a > 90 || b > 90 || c > 90)
                System.out.println("Obtuse Angled Triangle");
            else
                System.out.println("Acute Angled Triangle");
        } else {
            System.out.println("Invalid Triangle");
        }
    }
}