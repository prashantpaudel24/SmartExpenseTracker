public class Expense {

    double amount;
    String category;
    String description;

    public Expense(double amount, String category, String description) {
        this.amount = amount;
        this.category = category;
        this.description = description;
    }

    public String toFileString() {
        return amount + "," + category + "," + description;
    }

    public void display() {
        System.out.println("Amount: " + amount);
        System.out.println("Category: " + category);
        System.out.println("Description: " + description);
        System.out.println("----------------------");
    }
}