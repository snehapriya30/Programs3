import java.util.Scanner;

class Smith{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        int temp = n;
        int digitSum = 0;
        int factorSum = 0;
        int factors = 0;

        while (temp > 0) {
            digitSum += temp % 10;
            temp /= 10;
        }

        temp = n;

        for (int i = 2; i <= temp; i++) {
            while (temp % i == 0) {
                int x = i;

                while (x > 0) {
                    factorSum += x % 10;
                    x /= 10;
                }

                factors++;
                temp /= i;
            }
        }

        if (n > 1 && factors > 1 && digitSum == factorSum)
            System.out.println("Smith Number");
        else
            System.out.println("Not Smith Number");
    }
}