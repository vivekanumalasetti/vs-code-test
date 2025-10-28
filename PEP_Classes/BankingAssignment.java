 package PEP_Classes;
import java.util.*;

public class BankingAssignment {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter amount to withdraw: ");
        double withdraw = sc.nextDouble();

        BankAccount account = new BankAccount();

        if (account.getBalance() >= withdraw) {
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Error ! ");
        }

        sc.close();
    }
}

class BankAccount {
    private double balance = 25000;

    public void setDeposit(double amount) {
        this.balance += amount;
    }

    public double getBalance() {
        return this.balance;
    }
}


