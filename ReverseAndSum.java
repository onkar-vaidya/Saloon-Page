import java.util.Scanner;

class ReverseAndSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        int rev = 0, sum = 0;

        while (n != 0) {
            int d = n % 10;
            rev = rev * 10 + d;
            sum += d;
            n /= 10;
        }
        System.out.println("Reverse: " + rev);
        System.out.println("Sum of digits: " + sum);
    }
}
