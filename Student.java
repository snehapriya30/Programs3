import java.util.Scanner;

class Student {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks of 3 subjects: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int total = a + b + c;
        double avg = total / 3.0;

        System.out.println("1. Total");
        System.out.println("2. Average");
        System.out.println("3. Grade");

        System.out.print("Enter choice: ");
        int ch = sc.nextInt();

        switch (ch) {
            case 1:
                System.out.println("Total: " + total);
                break;

            case 2:
                System.out.println("Average: " + avg);
                break;

            case 3:
                if (avg >= 90)
                    System.out.println("Grade A");
                else if (avg >= 75)
                    System.out.println("Grade B");
                else if (avg >= 50)
                    System.out.println("Grade C");
                else
                    System.out.println("Fail");
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }
}