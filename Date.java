import java.util.Scanner;

class Date {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter day, month, year: ");
        int d = sc.nextInt();
        int m = sc.nextInt();
        int y = sc.nextInt();

        int days = 0;

        if (y > 0 && m >= 1 && m <= 12) {
            if (m == 2) {
                if (y % 400 == 0 || (y % 4 == 0 && y % 100 != 0))
                    days = 29;
                else
                    days = 28;
            } else if (m == 4 || m == 6 || m == 9 || m == 11) {
                days = 30;
            } else {
                days = 31;
            }
        }

        if (d >= 1 && d <= days)
            System.out.println("Valid Date");
        else
            System.out.println("Invalid Date");
    }
}