import java.util.Scanner;

import java.util.Arrays;

class EvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        Arrays.sort(a);

        int[] result = new int[n];

        int small = 0;
        int large = n - 1;

        for (int i = 0; i < n; i++) {
            if (i % 2 == 0)
                result[i] = a[small++];
            else
                result[i] = a[large--];
        }

        System.out.println("Rearranged Array:");

        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }
    }
}