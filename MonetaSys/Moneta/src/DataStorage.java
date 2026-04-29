import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class DataStorage {
    private static final String FILE_NAME = "moneta_data.txt";

    public static void saveData(Moneta moneta) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME));

            for (Account account : moneta.getAllAccounts()) {
                writer.println(account.toFileFormat());

                for (String line : account.getTransactionsAsFileLines()) {
                    writer.println(line);
                }
            }

            writer.close();
            System.out.println("Data saved successfully.");

        } catch (IOException e) {
            System.out.println("File Error: Could not save data.");
        }
    }

    public static void loadData(Moneta moneta) {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No saved data found. Starting a new session.");
            return;
        }

        try {
            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split("\\|");

                if (parts[0].equals("ACCOUNT")) {
                    String userName = parts[1];

                    try {
                        moneta.createAccount(userName);
                    } catch (DuplicateAccountException e) {
                        // Account already exists, so we skip creating it again.
                    }
                } else if (parts[0].equals("TRANSACTION")) {
                    String userName = parts[1];
                    String type = parts[2];
                    double amount = Double.parseDouble(parts[3]);
                    String description = parts[4];

                    Account account = moneta.getAccount(userName);

                    if (type.equals("Income")) {
                        account.addIncome(new Income(amount, description));
                    } else if (type.equals("Expense")) {
                        account.addExpense(new Expense(amount, description));
                    }
                }
            }

            fileScanner.close();
            System.out.println("Data loaded successfully.");

        } catch (IOException e) {
            System.out.println("File Error: Could not read data.");
        } catch (Exception e) {
            System.out.println("File Error: Saved data is not in the expected format.");
        }
    }

    private static String clean(String value) {
        return value.replace("|", " ").trim();
    }
}