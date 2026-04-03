package SBI_bank;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            Payment1 p = new Payment1();

            while (true) {
                System.out.println("\n1. Deposit (UPI)");
                System.out.println("2. Withdraw");
                System.out.println("3. Check Balance");
                System.out.println("4. Exit");
                System.out.println(" 5.gokul");

                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter amount to deposit: ");
                        int b = sc.nextInt();
                        p.upi(b);
                        break;

                    case 2:
                        System.out.print("Enter amount to withdraw: ");
                        int d = sc.nextInt();
                        p.withdraw(d);
                        break;

                    case 3:
                        System.out.println("Current Balance: " + p.card_balance);
                        break;

                    case 4:
                        System.out.println("Thank you!");
                        return;
                    
                    default:
                        System.out.println("Invalid option");
                }
            }
        }
    }
}