import java.util.Scanner;

class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int correctPin = 1234;
        int attempts = 0;

        while (attempts < 3) {
            System.out.print("Enter PIN: ");
            int pin = sc.nextInt();

            if (pin == correctPin) {
                System.out.println("Login Successful");
                return;
            } else {
                attempts++;
                System.out.println("Incorrect PIN");
            }
        }

        System.out.println("Maximum Attempts Reached");
    }
}