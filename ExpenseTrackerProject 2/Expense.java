// Expense.java
public class Expense {
    private String date;
    private String category;
    private double amount;

    // Constructor
    public Expense(String date, String category, double amount) {
        this.date = date;
        this.category = category;
        this.amount = amount;
    }

    // Convert expense to CSV line
    public String toCSV() {
        return date + "," + category + "," + amount;
    }

    // Display expense nicely
    @Override
    public String toString() {
        return "Date: " + date + ", Category: " + category + ", Amount: " + amount;
    }

    // Getter for amount
    public double getAmount() {
        return amount;
    }
}
