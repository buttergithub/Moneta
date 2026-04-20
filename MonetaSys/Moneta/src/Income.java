public class Income extends Transaction {

    public Income(double amount, String description) {
        super(amount, description);
    }

    @Override
    public void displayTransaction() {
        System.out.println("Income: " + getDescription() + " - Amount: " + getAmount());
    }
}