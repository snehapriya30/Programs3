import java.util.Scanner;

class Pronic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        boolean found = false;

        for (int i = 0; i * (i + 1) <= n; i++) {
            if (i * (i + 1) == n) {
                found = true;
                break;
            }
        }

        if (found)
            System.out.println("Pronic Number");
        else
            System.out.println("Not Pronic Number");
    }
}