import java.util.Scanner;

class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String msg) {
        super(msg);
    }
}

class BankWithdraw {
    public static void main(String[] args) {
        double balance = 5000;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount to withdraw: ");
        double amt = sc.nextDouble();

        try {
            if (amt > balance) {
                throw new InsufficientBalanceException("Insufficient Balance");
            }
            balance -= amt;
            System.out.println("Remaining Balance: " + balance);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}
