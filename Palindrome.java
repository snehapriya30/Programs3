import java.util.Scanner;

class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        int num = n + 1;

        while (true) {
            int temp = num;
            int rev = 0;

            while (temp > 0) {
                rev = rev * 10 + temp % 10;
                temp /= 10;
            }

            if (num == rev) {
                System.out.println("Next Palindrome: " + num);
                break;
            }

            num++;
        }
    }
}