import java.util.Scanner;

class Positive{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int[] result = new int[n];
        int k = 0;

        for (int i = 0; i < n; i++) {
            if (a[i] >= 0)
                result[k++] = a[i];
        }

        int positive = k;

        for (int i = 0; i < n; i++) {
            if (a[i] < 0)
                result[k++] = a[i];
        }

        int p = 0, q = positive;

        System.out.println("Rearranged Array:");

        while (p < positive && q < n) {
            System.out.print(result[p++] + " ");
            System.out.print(result[q++] + " ");
        }

        while (p < positive)
            System.out.print(result[p++] + " ");

        while (q < n)
            System.out.print(result[q++] + " ");
    }
}