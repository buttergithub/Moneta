public class Income extends Transaction {

    public Income(double amount, String description) {
        super(amount, description);
    }

    @Override
    public void displayTransaction() {
        System.out.println("Transaction Type: Income");
        System.out.println("Description: " + getDescription());
        System.out.println("Amount: " + getAmount());
    }
}