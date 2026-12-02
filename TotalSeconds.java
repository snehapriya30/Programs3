import java.util.Scanner;
class TotalSeconds {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter days: ");
        int d = sc.nextInt();
        System.out.print("Enter hours: ");
        int h = sc.nextInt();
        System.out.print("Enter minutes: ");
        int m = sc.nextInt();
        int seconds = d * 86400 + h * 3600 + m * 60;
        System.out.println("Total Seconds: " + seconds);
    }
}