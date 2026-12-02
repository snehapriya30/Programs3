import java.util.Scanner;

class KeithNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        int temp = n;
        int count = 0;

        while (temp > 0) {
            count++;
            temp /= 10;
        }

        int[] arr = new int[count];

        temp = n;

        for (int i = count - 1; i >= 0; i--) {
            arr[i] = temp % 10;
            temp /= 10;
        }

        int sum = 0;

        while (sum < n) {
            sum = 0;

            for (int i = 0; i < count; i++) {
                sum += arr[i];
            }

            for (int i = 0; i < count - 1; i++) {
                arr[i] = arr[i + 1];
            }

            arr[count - 1] = sum;

            if (sum == n) {
                System.out.println("Keith Number");
                return;
            }
        }

        System.out.println("Not Keith Number");
    }
}