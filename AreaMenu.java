import java.util.Scanner;

class AreaMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1.Circle  2.Triangle  3.Square");
        System.out.print("Enter choice: ");
        int ch = sc.nextInt();

        switch (ch) {
            case 1:
                System.out.print("Enter radius: ");
                double r = sc.nextDouble();
                System.out.println("Area: " + (3.14 * r * r));
                break;
            case 2:
                System.out.print("Enter base and height: ");
                double b = sc.nextDouble(), h = sc.nextDouble();
                System.out.println("Area: " + (0.5 * b * h));
                break;
            case 3:
                System.out.print("Enter side: ");
                double s = sc.nextDouble();
                System.out.println("Area: " + (s * s));
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
}
