import java.io.FileWriter;
import java.io.IOException;

public class FileManager {

    public static void saveExpense(Expense expense) {

        try {
            FileWriter writer = new FileWriter("expenses.txt", true);
            writer.write(expense.toFileString() + "\n");
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving expense.");
        }
    }
}