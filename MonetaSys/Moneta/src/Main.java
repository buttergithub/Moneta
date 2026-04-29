import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Moneta moneta = new Moneta();
        System.out.println(" Welcome to Moneta ");
        System.out.println(" Multi-User Budget Tracker ");

        int choice = 0;

        do {
            try {
                System.out.println("\n-------------------------------");
                System.out.println("Choose an option:");
                System.out.println("1. Create Account");
                System.out.println("2. Add Income");
                System.out.println("3. Add Expense");
                System.out.println("4. View Budget Summary");
                System.out.println("5. View Transaction History");
                System.out.println("6. View All Accounts");
                System.out.println("7. Remove Account");
                System.out.println("8. Save Data to File");
                System.out.println("9. Load Data from File");
                System.out.println("10. Exit");
                System.out.print("Enter your choice: ");

                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        createAccount(scanner, moneta);
                        break;

                    case 2:
                        handleIncome(scanner, moneta);
                        break;

                    case 3:
                        handleExpense(scanner, moneta);
                        break;

                    case 4:
                        viewSummary(scanner, moneta);
                        break;

                    case 5:
                        viewTransactionHistory(scanner, moneta);
                        break;

                    case 6:
                        moneta.displayAllAccounts();
                        break;

                    case 7:
                        removeAccount(scanner, moneta);
                        break;

                    case 8:
                        DataStorage.saveData(moneta);
                        break;

                    case 9:
                        DataStorage.loadData(moneta);
                        break;

                    case 10:
                        DataStorage.saveData(moneta);
                        System.out.println("\nThank you for using Moneta.");
                        System.out.println("Session ended successfully.");
                        break;

                    default:
                        System.out.println("Error: Invalid menu choice. Please choose from 1 to 10.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Error: Invalid input. Please enter a number from 1 to 10.");
                scanner.nextLine();
            } catch (MonetaException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected Error: " + e.getMessage());
            }

        } while (choice != 10);
    }

    public static void createAccount(Scanner scanner, Moneta moneta) {
        System.out.print("Enter user name: ");
        String name = scanner.nextLine();
        moneta.createAccount(name);
    }

    public static void handleIncome(Scanner scanner, Moneta moneta) {
        try {
            System.out.print("Enter account name: ");
            String accountName = scanner.nextLine();

            Account account = moneta.getAccount(accountName);

            System.out.print("Enter income amount: ");
            double incomeAmount = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Enter income description: ");
            String incomeDesc = scanner.nextLine();

            Income income = new Income(incomeAmount, incomeDesc);
            account.addIncome(income);

        } catch (InvalidAmountException | AccountNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid number for income.");
            scanner.nextLine();
        }
    }

    public static void handleExpense(Scanner scanner, Moneta moneta) {
        try {
            System.out.print("Enter account name: ");
            String accountName = scanner.nextLine();

            Account account = moneta.getAccount(accountName);

            System.out.print("Enter expense amount: ");
            double expenseAmount = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Enter expense description: ");
            String expenseDesc = scanner.nextLine();

            Expense expense = new Expense(expenseAmount, expenseDesc);
            account.addExpense(expense);

        } catch (InvalidAmountException | InsufficientBalanceException | AccountNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid number for expense.");
            scanner.nextLine();
        }
    }

    public static void viewSummary(Scanner scanner, Moneta moneta) {
        try {
            System.out.print("Enter account name: ");
            String accountName = scanner.nextLine();

            Account account = moneta.getAccount(accountName);
            account.displaySummary();

        } catch (AccountNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void viewTransactionHistory(Scanner scanner, Moneta moneta) {
        try {
            System.out.print("Enter account name: ");
            String accountName = scanner.nextLine();

            Account account = moneta.getAccount(accountName);
            account.displayAllTransactions();

        } catch (AccountNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void removeAccount(Scanner scanner, Moneta moneta) {
        try {
            System.out.print("Enter account name to remove: ");
            String accountName = scanner.nextLine();

            moneta.removeAccount(accountName);

        } catch (AccountNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}