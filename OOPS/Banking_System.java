package OOPS;

// Abstract base class
abstract class Account {
    private String accountNumber;
    private double balance;

    // Constructor
    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Getters and Setters - Encapsulation
    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    // Deposit and Withdraw methods
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: ₹" + amount);
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: ₹" + amount);
        } else {
            System.out.println("Invalid or insufficient balance.");
        }
    }

    // Abstract method for interest
    public abstract double calculateInterest();
}

// SavingsAccount class
class SavingsAccount extends Account {
    private final double interestRate = 0.05;

    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double calculateInterest() {
        return getBalance() * interestRate;
    }
}

// CurrentAccount class
class CurrentAccount extends Account {
    private final double interestRate = 0.02;

    public CurrentAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double calculateInterest() {
        return getBalance() * interestRate;
    }
}

// Main class
public class Banking_System {
    public static void main(String[] args) {
        // Polymorphism using base class reference
        Account acc1 = new SavingsAccount("D N S", 10000);
        Account acc2 = new CurrentAccount("RAM", 15000);

        // Demonstrating polymorphic behavior
        System.out.println("Account: " + acc1.getAccountNumber());
        System.out.println("Balance: ₹" + acc1.getBalance());
        System.out.println("Interest: ₹" + acc1.calculateInterest());
        System.out.println("------------------------------");

        System.out.println("Account: " + acc2.getAccountNumber());
        System.out.println("Balance: ₹" + acc2.getBalance());
        System.out.println("Interest: ₹" + acc2.calculateInterest());
    }
}
