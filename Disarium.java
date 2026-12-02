import java.util.Scanner;

class Disarium {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        int temp = n;
        int count = 0;
        int sum = 0;

        while (temp > 0) {
            count++;
            temp /= 10;
        }

        temp = n;

        while (temp > 0) {
            int digit = temp % 10;
            sum += (int) Math.pow(digit, count);
            count--;
            temp /= 10;
        }

        if (n >= 0 && sum == n)
            System.out.println("Disarium Number");
        else
            System.out.println("Not Disarium Number");
    }
}