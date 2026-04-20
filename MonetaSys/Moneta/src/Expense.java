public class Expense extends Transaction {

    public Expense(double amount, String description) {
        super(amount, description);
    }

    @Override
    public void displayTransaction() {
        System.out.println("Expense: " + getDescription() + " - Amount: " + getAmount());
    }
}