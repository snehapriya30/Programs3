import java.util.Scanner;
class One {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        if ((n % 4 == 0) != (n % 6 == 0))
            System.out.println("Multiple of Exactly One");
        else
            System.out.println("Not a Multiple of Exactly One");
    }
}