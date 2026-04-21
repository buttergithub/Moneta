public class Moneta {
    private User user;
    private double totalIncome;
    private double totalExpense;
    private int transactionCount;
    private int incomeCount;
    private int expenseCount;

    private Transaction[] transactions;
    private int transactionIndex;

    public Moneta(User user) {
        this.user = user;
        this.totalIncome = 0;
        this.totalExpense = 0;
        this.transactionCount = 0;
        this.incomeCount = 0;
        this.expenseCount = 0;

        this.transactions = new Transaction[100];
        this.transactionIndex = 0;
    }

    public User getUser() {
        return user;
    }

    public double getTotalIncome() {
        return totalIncome;
    }

    public double getTotalExpense() {
        return totalExpense;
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

        totalIncome += income.getAmount();
        transactionCount++;
        incomeCount++;
        storeTransaction(income);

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

        totalExpense += expense.getAmount();
        transactionCount++;
        expenseCount++;
        storeTransaction(expense);

        System.out.println("\nExpense recorded successfully.");
        expense.displayTransaction();
        System.out.println("Updated Balance: " + getBalance());
    }

    public double getBalance() {
        return totalIncome - totalExpense;
    }

    public void displaySummary() {
        System.out.println("\n====================================");
        System.out.println("         MONETA BUDGET SUMMARY");
        System.out.println("====================================");
        System.out.println("User: " + user.getName());
        System.out.println("Total Income: " + totalIncome);
        System.out.println("Total Expense: " + totalExpense);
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
        System.out.println("\n====================================");
        System.out.println("       MONETA TRANSACTION HISTORY");
        System.out.println("====================================");

        if (transactionIndex == 0) {
            System.out.println("No transactions recorded yet.");
            return;
        }

        for (int i = 0; i < transactionIndex; i++) {
            System.out.println("\nTransaction " + (i + 1) + ":");
            transactions[i].displayTransaction();
        }
    }

    private void storeTransaction(Transaction transaction) {
        if (transactionIndex < transactions.length) {
            transactions[transactionIndex] = transaction;
            transactionIndex++;
        } else {
            System.out.println("Warning: Transaction storage is full. Cannot store more transactions.");
        }
    }

    private void validateTransactionDescription(String description) {
        if (description == null || description.trim().isEmpty()) {
            throw new InvalidAmountException("Transaction description cannot be empty.");
        }
    }
}