import java.util.Scanner;

class Kaprekar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        long square = (long) n * n;
        long temp = square;
        int digits = 0;

        while (temp > 0) {
            digits++;
            temp /= 10;
        }

        long divisor = 1;

        for (int i = 0; i < digits; i++) {
            divisor *= 10;
        }

        long left = square / divisor;
        long right = square % divisor;

        if (n > 0 && left + right == n)
            System.out.println("Kaprekar Number");
        else
            System.out.println("Not Kaprekar Number");
    }
}