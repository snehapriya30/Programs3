import java.util.Scanner;

class Time {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hours worked: ");
        int hours = sc.nextInt();

        int overtime = 0;

        if (hours > 40)
            overtime = (hours - 40) * 100;

        System.out.println("Overtime Payment: " + overtime);
    }
}