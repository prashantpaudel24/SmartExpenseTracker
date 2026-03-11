import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double budget = 5000;

        while (true) {
            System.out.println("\n==== Smart Expense Tracker ====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Total Expenses");
            System.out.println("4. Exit");

            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Amount: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Category: ");
                    String category = scanner.nextLine();

                    System.out.print("Description: ");
                    String desc = scanner.nextLine();

                    ExpenseDAO.addExpense(amount, category, desc);

                    if (amount > budget) {
                        System.out.println("⚠ Budget exceeded warning!");
                    }
                    break;

                case 2:
                    ExpenseDAO.viewExpenses();
                    break;

                case 3:
                    ExpenseDAO.totalExpenses();
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}