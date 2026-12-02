import java.util.Scanner;

class Increase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int count = 1, max = 1;

        for (int i = 1; i < n; i++) {
            if (a[i] > a[i - 1]) {
                count++;
            } else {
                count = 1;
            }

            if (count > max)
                max = count;
        }

        System.out.println("Longest Increasing Length: " + max);
    }
}