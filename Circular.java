import java.util.Scanner;

class Circular{

    static boolean isPrime(int n) {
        if (n < 2)
            return false;

        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0)
                return false;
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        int temp = n;
        int digits = 0;

        while (temp > 0) {
            digits++;
            temp /= 10;
        }

        int divisor = 1;

        for (int i = 1; i < digits; i++) {
            divisor *= 10;
        }

        boolean circular = true;
        temp = n;

        for (int i = 0; i < digits; i++) {
            if (!isPrime(temp)) {
                circular = false;
                break;
            }

            int last = temp % 10;
            temp = last * divisor + temp / 10;
        }

        if (circular)
            System.out.println("Circular Prime");
        else
            System.out.println("Not Circular Prime");
    }
}