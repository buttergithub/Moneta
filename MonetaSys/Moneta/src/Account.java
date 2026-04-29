import java.util.ArrayList;
import java.util.List;

public class Account {
    private User user;
    private int transactionCount;
    private int incomeCount;
    private int expenseCount;

    // List is used to represent a one-to-many relationship.
    // One account can store many transactions.
    private List<Transaction> transactions;

    public Account(User user) {
        this.user = user;
        this.transactionCount = 0;
        this.incomeCount = 0;
        this.expenseCount = 0;
        this.transactions = new ArrayList<>();
    }

    public User getUser() {
        return user;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public int getIncomeCount() {
        return incomeCount;
    }

    public int getExpenseCount() {
        return expenseCount;
    }

    public void addIncome(Income income) {
        validateTransactionDescription(income.getDescription());

        if (income.getAmount() <= 0) {
            throw new InvalidAmountException("Income amount must be greater than 0.");
        }

        transactions.add(income);
        transactionCount++;
        incomeCount++;

        System.out.println("\nIncome recorded successfully.");
        income.displayTransaction();
        System.out.println("Updated Balance: " + getBalance());
    }

    public void addExpense(Expense expense) {
        validateTransactionDescription(expense.getDescription());

        if (expense.getAmount() <= 0) {
            throw new InvalidAmountException("Expense amount must be greater than 0.");
        }

        if (expense.getAmount() > getBalance()) {
            throw new InsufficientBalanceException(
                    "Expense exceeds available balance. Current balance is " + getBalance() + "."
            );
        }

        transactions.add(expense);
        transactionCount++;
        expenseCount++;

        System.out.println("\nExpense recorded successfully.");
        expense.displayTransaction();
        System.out.println("Updated Balance: " + getBalance());
    }

    public double getTotalIncome() {
        double totalIncome = 0;

        for (Transaction transaction : transactions) {
            if (transaction.getTransactionType().equals("Income")) {
                totalIncome += transaction.getAmount();
            }
        }

        return totalIncome;
    }

    public double getTotalExpense() {
        double totalExpense = 0;

        for (Transaction transaction : transactions) {
            if (transaction.getTransactionType().equals("Expense")) {
                totalExpense += transaction.getAmount();
            }
        }

        return totalExpense;
    }

    public double getBalance() {
        double balance = 0;

        for (Transaction transaction : transactions) {
            balance = transaction.calculateEffect(balance);
        }

        return balance;
    }

    public void displaySummary() {
        System.out.println("MONETA BUDGET SUMMARY");
        System.out.println("User: " + user.getName());
        System.out.println("Total Income: " + getTotalIncome());
        System.out.println("Total Expense: " + getTotalExpense());
        System.out.println("Remaining Balance: " + getBalance());
        System.out.println("Total Transactions: " + transactionCount);
        System.out.println("Number of Income Entries: " + incomeCount);
        System.out.println("Number of Expense Entries: " + expenseCount);

        if (getBalance() == 0) {
            System.out.println("Financial Status: Neutral balance.");
        } else if (getBalance() > 0) {
            System.out.println("Financial Status: Positive balance.");
        } else {
            System.out.println("Financial Status: Negative balance.");
        }
    }

    public void displayAllTransactions() {
        System.out.println(" MONETA TRANSACTION HISTORY ");


        if (transactions.isEmpty()) {
            System.out.println("No transactions recorded yet.");
            return;
        }

        for (int i = 0; i < transactions.size(); i++) {
            System.out.println("\nTransaction " + (i + 1) + ":");
            transactions.get(i).displayTransaction();
        }
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public String toFileFormat() {
        return "ACCOUNT|" + user.getName();
    }

    public List<String> getTransactionsAsFileLines() {
        List<String> lines = new ArrayList<>();

        for (Transaction transaction : transactions) {
            String line = "TRANSACTION|"
                    + user.getName() + "|"
                    + transaction.getTransactionType() + "|"
                    + transaction.getAmount() + "|"
                    + transaction.getDescription();

            lines.add(line);
        }

        return lines;
    }

    private void validateTransactionDescription(String description) {
        if (description == null || description.trim().isEmpty()) {
            throw new InvalidAmountException("Transaction description cannot be empty.");
        }
    }
}