import java.util.ArrayList;

public class ExpenseManager {

    ArrayList<Expense> expenses = new ArrayList<>();

    public void addExpense(Expense expense) {
        expenses.add(expense);
        FileManager.saveExpense(expense);
    }

    public void viewExpenses() {

        if (expenses.isEmpty()) {
            System.out.println("No expenses yet.");
            return;
        }

        for (Expense e : expenses) {
            e.display();
        }
    }

    public void totalExpenses() {

        double total = 0;

        for (Expense e : expenses) {
            total += e.amount;
        }

        System.out.println("Total Expenses: " + total);
    }
}