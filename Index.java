import java.util.Scanner;

class Index {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int[] a = new int[n];
        int total = 0;

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            total += a[i];
        }

        int left = 0;

        for (int i = 0; i < n; i++) {
            total -= a[i];

            if (left == total) {
                System.out.println("Equilibrium Index: " + i);
                return;
            }

            left += a[i];
        }

        System.out.println("No Equilibrium Index");
    }
}