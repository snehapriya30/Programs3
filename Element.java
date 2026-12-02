import java.util.Scanner;

class Element {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int candidate = 0;
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (count == 0) {
                candidate = a[i];
            }

            if (a[i] == candidate)
                count++;
            else
                count--;
        }

        count = 0;

        for (int i = 0; i < n; i++) {
            if (a[i] == candidate)
                count++;
        }

        if (count > n / 2)
            System.out.println("Majority Element: " + candidate);
        else
            System.out.println("No Majority Element");
    }
}