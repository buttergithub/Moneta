public class Expense extends Transaction {

    public Expense(double amount, String description) {
        super(amount, description);
    }

    @Override
    public void displayTransaction() {
        System.out.println("Transaction Type: Expense");
        System.out.println("Description: " + getDescription());
        System.out.println("Amount: " + getAmount());
    }
}