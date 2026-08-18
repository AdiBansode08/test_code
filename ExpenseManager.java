import java.io.*;
import java.util.*;

public class ExpenseManager {

    private ArrayList<Expense> expenses;
    private final String FILE_NAME = "expenses.dat";

    public ExpenseManager() {
        expenses = loadExpenses();
    }

    // Add Expense
    public void addExpense(Expense expense) {
        expenses.add(expense);
        saveExpenses();
        System.out.println("Expense Added Successfully!\n");
    }

    // View Expenses
    public void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No Expenses Found!\n");
            return;
        }

        System.out.println("\n===== ALL EXPENSES =====");
        for (Expense expense : expenses) {
            System.out.println(expense);
        }
        System.out.println();
    }

    // Update Expense
    public void updateExpense(int id, Scanner sc) {
        for (Expense expense : expenses) {
            if (expense.getId() == id) {

                System.out.print("Enter New Date: ");
                expense.setDate(sc.nextLine());

                System.out.print("Enter New Amount: ");
                expense.setAmount(sc.nextDouble());
                sc.nextLine();

                System.out.print("Enter New Category: ");
                expense.setCategory(sc.nextLine());

                System.out.print("Enter New Description: ");
                expense.setDescription(sc.nextLine());

                saveExpenses();
                System.out.println("Expense Updated Successfully!\n");
                return;
            }
        }

        System.out.println("Expense ID Not Found!\n");
    }

    // Delete Expense
    public void deleteExpense(int id) {
        Iterator<Expense> iterator = expenses.iterator();

        while (iterator.hasNext()) {
            Expense expense = iterator.next();

            if (expense.getId() == id) {
                iterator.remove();
                saveExpenses();
                System.out.println("Expense Deleted Successfully!\n");
                return;
            }
        }

        System.out.println("Expense ID Not Found!\n");
    }

    // Total Expense
    public void showTotalExpense() {
        double total = 0;

        for (Expense expense : expenses) {
            total += expense.getAmount();
        }

        System.out.println("Total Expense: ₹" + total + "\n");
    }

    // Filter By Category
    public void filterByCategory(String category) {
        boolean found = false;

        System.out.println("\n===== FILTERED EXPENSES =====");

        for (Expense expense : expenses) {
            if (expense.getCategory().equalsIgnoreCase(category)) {
                System.out.println(expense);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Expenses Found In This Category!");
        }

        System.out.println();
    }

    // Monthly Report
    public void monthlyReport(String month) {
        double total = 0;

        System.out.println("\n===== MONTHLY REPORT =====");

        for (Expense expense : expenses) {
            if (expense.getDate().contains(month)) {
                System.out.println(expense);
                total += expense.getAmount();
            }
        }

        System.out.println("Total Monthly Expense: ₹" + total + "\n");
    }

    // Save Expenses
    private void saveExpenses() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(expenses);
        } catch (IOException e) {
            System.out.println("Error Saving Expenses!");
        }
    }

    // Load Expenses
    private ArrayList<Expense> loadExpenses() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (ArrayList<Expense>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
