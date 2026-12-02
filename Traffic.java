import java.util.Scanner;

class Traffic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter signal color: ");
        String color = sc.next().toUpperCase();

        switch (color) {
            case "RED":
                System.out.println("STOP");
                break;

            case "YELLOW":
                System.out.println("WAIT");
                break;

            case "GREEN":
                System.out.println("GO");
                break;

            default:
                System.out.println("Invalid Signal");
        }
    }
}