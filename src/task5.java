import java.util.Scanner;

class BankAccount {
    int accountNumber;
    int balance;

    void deposit(int amount) {
        balance = balance + amount;
    }

    void withdraw(int amount) {
        balance = balance - amount;
    }
}

public class task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankAccount account = new BankAccount();

        account.balance = sc.nextInt();

        while (sc.hasNext()) {
            String operation = sc.next();

            int amount = sc.nextInt();

            if (operation.equals("deposit")) {
                account.deposit(amount);
            } else if (operation.equals("withdraw")) {
                account.withdraw(amount);
            }
        }

        System.out.println(account.balance);
    }
}
