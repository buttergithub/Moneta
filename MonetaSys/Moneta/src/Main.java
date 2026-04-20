import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Moneta");

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        User user = new User(name);

        double totalIncome = 0;
        double totalExpense = 0;

        int choice;

        do {
            System.out.println("\nHello, " + user.getName());
            System.out.println("Choose an option:");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter income amount: ");
                    double incomeAmount = scanner.nextDouble();
                    scanner.nextLine();

                    if (incomeAmount <= 0) {
                        System.out.println("Income amount must be greater than 0.");
                        break;
                    }

                    System.out.print("Enter income description: ");
                    String incomeDesc = scanner.nextLine();

                    Income income = new Income(incomeAmount, incomeDesc);
                    income.displayTransaction();

                    totalIncome += income.getAmount();
                    System.out.println("Income added successfully.");
                    break;

                case 2:
                    System.out.print("Enter expense amount: ");
                    double expenseAmount = scanner.nextDouble();
                    scanner.nextLine();

                    if (expenseAmount <= 0) {
                        System.out.println("Expense amount must be greater than 0.");
                        break;
                    }

                    System.out.print("Enter expense description: ");
                    String expenseDesc = scanner.nextLine();

                    Expense expense = new Expense(expenseAmount, expenseDesc);
                    expense.displayTransaction();

                    totalExpense += expense.getAmount();
                    System.out.println("Expense added successfully.");
                    break;

                case 3:
                    double balance = totalIncome - totalExpense;
                    System.out.println("\n--- Budget Summary ---");
                    System.out.println("Total Income: " + totalIncome);
                    System.out.println("Total Expense: " + totalExpense);
                    System.out.println("Remaining Balance: " + balance);
                    break;

                case 4:
                    System.out.println("Thank you for using Moneta.");
                    break;

                default:
                    System.out.println("Invalid choice. Please choose from 1 to 4.");
            }

        } while (choice != 4);

        scanner.close();
    }
}