import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();

        int choice;

        do {
            System.out.println("========== EXPENSE TRACKER ==========");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Update Expense");
            System.out.println("4. Delete Expense");
            System.out.println("5. Show Total Expense");
            System.out.println("6. Filter By Category");
            System.out.println("7. Monthly Report");
            System.out.println("8. Exit");
            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    try {
                        System.out.print("Enter Expense ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Date (dd-mm-yyyy): ");
                        String date = sc.nextLine();

                        System.out.print("Enter Amount: ");
                        double amount = sc.nextDouble();
                        sc.nextLine();

                        System.out.print("Enter Category: ");
                        String category = sc.nextLine();

                        System.out.print("Enter Description: ");
                        String description = sc.nextLine();

                        Expense expense = new Expense(id, date, amount, category, description);
                        manager.addExpense(expense);

                    } catch (Exception e) {
                        System.out.println("Invalid Input!\n");
                        sc.nextLine();
                    }
                    break;

                case 2:
                    manager.viewExpenses();
                    break;

                case 3:
                    System.out.print("Enter Expense ID To Update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    manager.updateExpense(updateId, sc);
                    break;

                case 4:
                    System.out.print("Enter Expense ID To Delete: ");
                    int deleteId = sc.nextInt();
                    sc.nextLine();
                    manager.deleteExpense(deleteId);
                    break;

                case 5:
                    manager.showTotalExpense();
                    break;

                case 6:
                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();
                    manager.filterByCategory(category);
                    break;

                case 7:
                    System.out.print("Enter Month (mm-yyyy): ");
                    String month = sc.nextLine();
                    manager.monthlyReport(month);
                    break;

                case 8:
                    System.out.println("Thank You For Using Expense Tracker!");
                    break;

                default:
                    System.out.println("Invalid Choice! Try Again.\n");
            }

        } while (choice != 8);

        sc.close();
    }
}
