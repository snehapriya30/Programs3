import java.util.Scanner;

class Work{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter login hour and minute: ");
        int h1 = sc.nextInt();
        int m1 = sc.nextInt();

        System.out.print("Enter logout hour and minute: ");
        int h2 = sc.nextInt();
        int m2 = sc.nextInt();

        int start = h1 * 60 + m1;
        int end = h2 * 60 + m2;

        int total = end - start;

        System.out.println("Working Hours: " +
                total / 60 + " hours " + total % 60 + " minutes");
    }
}