import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Moneta moneta = null;

        System.out.println("====================================");
        System.out.println("       Welcome to Moneta");
        System.out.println(" Personal Budget Tracker System");
        System.out.println("====================================");

        while (moneta == null) {
            try {
                System.out.print("Enter your name: ");
                String name = scanner.nextLine();

                User user = new User(name);
                moneta = new Moneta(user);

                System.out.println("\nAccount created successfully for " + user.getName() + ".");
            } catch (InvalidNameException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        int choice = 0;

        do {
            try {
                System.out.println("\n====================================");
                System.out.println("Hello, " + moneta.getUser().getName());
                System.out.println("Choose an option:");
                System.out.println("1. Add Income");
                System.out.println("2. Add Expense");
                System.out.println("3. View Budget Summary");
                System.out.println("4. View Transaction History");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");

                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        handleIncome(scanner, moneta);
                        break;

                    case 2:
                        handleExpense(scanner, moneta);
                        break;

                    case 3:
                        moneta.displaySummary();
                        break;

                    case 4:
                        moneta.displayAllTransactions();
                        break;

                    case 5:
                        System.out.println("\nThank you for using Moneta.");
                        System.out.println("Session ended successfully.");
                        break;

                    default:
                        System.out.println("Error: Invalid menu choice. Please choose from 1 to 5.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Error: Invalid input. Please enter a number from 1 to 5.");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Unexpected Error: " + e.getMessage());
            }

        } while (choice != 5);
    }

    public static void handleIncome(Scanner scanner, Moneta moneta) {
        try {
            System.out.print("Enter income amount: ");
            double incomeAmount = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Enter income description: ");
            String incomeDesc = scanner.nextLine();

            Income income = new Income(incomeAmount, incomeDesc);
            moneta.addIncome(income);

        } catch (InvalidAmountException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid number for income.");
            scanner.nextLine();
        }
    }

    public static void handleExpense(Scanner scanner, Moneta moneta) {
        try {
            System.out.print("Enter expense amount: ");
            double expenseAmount = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Enter expense description: ");
            String expenseDesc = scanner.nextLine();

            Expense expense = new Expense(expenseAmount, expenseDesc);
            moneta.addExpense(expense);

        } catch (InvalidAmountException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InsufficientBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid number for expense.");
            scanner.nextLine();
        }
    }
}