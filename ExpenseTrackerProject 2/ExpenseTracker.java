import java.io.*;
import java.util.*;

public class ExpenseTracker {
    private static final String FILE_NAME = "expenses.csv"; // File name
    private static List<Expense> expenses = new ArrayList<>(); // Store expenses in memory

    public static void main(String[] args) {
        loadExpenses(); // Load previous data
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n====== Expense Tracker ======");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Calculate Total Expenses");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    addExpense(sc);
                    break;
                case 2:
                    viewExpenses();
                    break;
                case 3:
                    calculateTotal();
                    break;
                case 4:
                    saveExpenses();
                    System.out.println("Exiting... Expenses saved!");
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }

        } while (choice != 4);

        sc.close();
    }

    // Add new expense
    private static void addExpense(Scanner sc) {
        System.out.print("Enter date (yyyy-mm-dd): ");
        String date = sc.nextLine();
        System.out.print("Enter category (Food/Travel/Other): ");
        String category = sc.nextLine();
        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        sc.nextLine(); // Consume newline

        Expense expense = new Expense(date, category, amount);
        expenses.add(expense);
        System.out.println("Expense added successfully!");
    }

    // View all expenses
    private static void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
        } else {
            System.out.println("\n--- All Expenses ---");
            for (Expense e : expenses) {
                System.out.println(e);
            }
        }
    }

    // Calculate total expenses
    private static void calculateTotal() {
        double total = 0;
        for (Expense e : expenses) {
            total += e.getAmount();
        }
        System.out.println("Total Expenses: " + total);
    }

    // Load expenses from CSV file
    private static void loadExpenses() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    expenses.add(new Expense(parts[0], parts[1], Double.parseDouble(parts[2])));
                }
            }
        } catch (IOException e) {
            System.out.println("No previous expense file found, starting fresh.");
        }
    }

    // Save expenses to CSV file
    private static void saveExpenses() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Expense e : expenses) {
                bw.write(e.toCSV());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving expenses.");
        }
    }
}
