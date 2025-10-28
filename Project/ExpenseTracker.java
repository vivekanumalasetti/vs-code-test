package Project;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

class Expense {
    String category;
    double amount;
    LocalDate date;

    Expense(String category, double amount, LocalDate date) {
        this.category = category;
        this.amount = amount;
        this.date = date;
    }

    @Override
    public String toString() {
        return category + "," + amount + "," + date;
    }

    public static Expense fromString(String line) {
        String[] parts = line.split(",");
        return new Expense(parts[0], Double.parseDouble(parts[1]), LocalDate.parse(parts[2]));
    }
}

public class ExpenseTracker {
    private static final String FILE_NAME = "expenses.txt";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    // Save expense to file
    private static void saveExpense(Expense expense) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(expense.toString() + "\n");
        } catch (IOException e) {
            System.out.println("Error saving expense: " + e.getMessage());
        }
    }

    // Load all expenses from file
    private static List<Expense> loadExpenses() {
        List<Expense> expenses = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                expenses.add(Expense.fromString(line));
            }
        } catch (IOException e) {
            // ignore if file not found (first run)
        }
        return expenses;
    }

    // Show monthly summary
    private static void showMonthlySummary(List<Expense> expenses, int year, int month) {
        double total = 0;
        System.out.println("\nExpenses for " + year + "-" + String.format("%02d", month) + ":");
        for (Expense e : expenses) {
            if (e.date.getYear() == year && e.date.getMonthValue() == month) {
                System.out.printf("  %-10s | %7.2f | %s\n", e.category, e.amount, e.date);
                total += e.amount;
            }
        }
        System.out.println("Total spent: " + total + "\n");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Expense> expenses = loadExpenses();

        while (true) {
            System.out.println("===== Expense Tracker =====");
            System.out.println("1. Add Expense");
            System.out.println("2. Show Monthly Summary");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 1) {
                System.out.print("Enter category: ");
                String category = sc.nextLine();
                System.out.print("Enter amount: ");
                double amount = sc.nextDouble();
                sc.nextLine();
                System.out.print("Enter date (YYYY-MM-DD): ");
                String dateStr = sc.nextLine();
                LocalDate date = LocalDate.parse(dateStr, FORMATTER);

                Expense e = new Expense(category, amount, date);
                expenses.add(e);
                saveExpense(e);
                System.out.println("Expense added!\n");

            } else if (choice == 2) {
                System.out.print("Enter year (YYYY): ");
                int year = sc.nextInt();
                System.out.print("Enter month (1-12): ");
                int month = sc.nextInt();
                showMonthlySummary(expenses, year, month);

            } else if (choice == 3) {
                System.out.println("Exiting... Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}

