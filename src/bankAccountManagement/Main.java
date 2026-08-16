package bankAccountManagement;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Account account;

        System.out.print("Enter account number: ");
        int accNumber = sc.nextInt();
        System.out.print("Enter account holder: ");
        sc.nextLine(); // -> Consuming the line break of sc.nextInt above.
        String holder = sc.nextLine();
        System.out.print("Is there na initial deposit (y/n)? ");
        char answer = sc.next().charAt(0);
        if (answer == 'y') {
            System.out.print("Enter initial deposit value: ");
            double initialDepositValue = sc.nextDouble();
            account = new Account(accNumber, holder, initialDepositValue);
        }

        else {
            account = new Account(accNumber, holder);
        }

        System.out.println();
        System.out.println("Account data:");
        System.out.println(account);

        System.out.println();
        System.out.print("Enter a deposit value: ");
        double depositValue = sc.nextDouble();
        account.deposit(depositValue);
        System.out.println("Updated account data:");
        System.out.println(account);

        System.out.println();
        System.out.print("Enter a withdraw value: ");
        double withdrawValue = sc.nextDouble();
        account.withDraw(withdrawValue);
        System.out.println("Updated account data:");
        System.out.println(account);

    }
}
