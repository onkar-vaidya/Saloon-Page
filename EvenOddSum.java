import java.util.Scanner;

class EvenOddSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter count: ");
        int n = sc.nextInt();
        int even = 0, odd = 0;

        System.out.println("Enter numbers:");
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (x % 2 == 0) even += x;
            else odd += x;
        }
        System.out.println("Even Sum: " + even);
        System.out.println("Odd Sum: " + odd);
    }
}
