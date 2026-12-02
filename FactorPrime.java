import java.util.Scanner;

class FactorPrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        System.out.println("Factor Pairs:");

        for (int i = 1; i <= n / i; i++) {
            if (n % i == 0) {
                System.out.println(i + " x " + (n / i));
            }
        }
    }
}