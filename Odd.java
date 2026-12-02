import java.util.Scanner;

class Odd{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int result = 0;

        for (int i = 0; i < n; i++) {
            result = result ^ a[i];
        }

        System.out.println("Odd Occurring Element: " + result);
    }
}