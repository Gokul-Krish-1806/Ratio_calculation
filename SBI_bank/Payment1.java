package SBI_bank;

public class Payment1 implements payment {

    int card_balance = 0;

    public int upi(int b) {
        if (b > 0) {
            card_balance += b;
            System.out.println("Amount Deposited: " + b);
        } else {
            System.out.println("Invalid amount");
        }
        return card_balance;
    }

    public int withdraw(int d) {
        if (d > card_balance) {
            System.out.println("Insufficient Money");
        } else {
            card_balance -= d;
            System.out.println("Withdrawn: " + d);
        }
        return card_balance;
    }
}