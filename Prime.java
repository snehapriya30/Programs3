import java.util.Scanner;

class Prime{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = Math.abs(sc.nextInt());

        int max = -1;

        while (n > 0) {
            int digit = n % 10;

            if (digit == 2 || digit == 3 ||
                digit == 5 || digit == 7) {

                if (digit > max)
                    max = digit;
            }

            n /= 10;
        }

        if (max == -1)
            System.out.println("No Prime Digit");
        else
            System.out.println("Largest Prime Digit: " + max);
    }
}