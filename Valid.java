import java.util.Scanner;

class Valid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hour and minute: ");
        int h = sc.nextInt();
        int m = sc.nextInt();

        if (h >= 0 && h <= 23 && m >= 0 && m <= 59)
            System.out.println("Valid Time");
        else
            System.out.println("Invalid Time");
    }
}