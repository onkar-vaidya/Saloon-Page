import java.util.Scanner;

class ZeroException extends Exception {
    ZeroException(String msg) {
        super(msg);
    }
}

class CheckPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        String s = sc.nextLine();

        try {
            int n = Integer.parseInt(s);
            if (n == 0) {
                throw new ZeroException("Number is Zero");
            }
            int temp = n, rev = 0;
            while (temp != 0) {
                rev = rev * 10 + (temp % 10);
                temp /= 10;
            }
            if (n == rev)
                System.out.println("Palindrome");
            else
                System.out.println("Not Palindrome");
        } catch (NumberFormatException e) {
            System.out.println("Number is Invalid");
        } catch (ZeroException e) {
            System.out.println(e.getMessage());
        }
    }
}
