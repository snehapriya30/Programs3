import java.util.Scanner;
class Attendance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter attended classes: ");
        int attended = sc.nextInt();
        System.out.print("Enter conducted classes: ");
        int conducted = sc.nextInt();
        double percentage = (double) attended / conducted * 100;
        System.out.println("Attendance: " + percentage + "%");
    }
}