import java.util.*;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ExpenseService service  = new ExpenseService();
        int nextId = 1;

        while (true) {
            System.out.println("\n--- Expense Tracker ---");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Filter by Category");
            System.out.println("4. Delete Expense by ID");
            System.out.println("5. Show Total Spent");
            System.out.println("6. Exit");
            System.out.println("Choose an option: ");

            int choice = scanner.nextInt(); //consume the leftover newline
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Title: ");
                    String title = scanner.nextLine();
                    System.out.println("Amount: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.println("Category: ");
                    String category = scanner.nextLine();

                    service.addExpense(new Expense(nextId++, title, amount, category));
                    System.out.println("Expense added!");
                    break;

                    case 2:
                        List<Expense> allExpenses = service.getAllExpenses();
                        if (allExpenses.isEmpty()) {
                            System.out.println("No expenses yet.");
                        } else {
                            for (Expense e: allExpenses){
                                System.out.println(e);
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Enter category: ");
                        String cat = scanner.nextLine();
                        List<Expense> filtered = service.getExpensesByCategory(cat);
                        if(filtered.isEmpty()) {
                            System.out.println("No expenses found in " + cat);
                        } else {
                            for (Expense e : filtered) {
                                System.out.println(e);
                            }
                        }
                        break;

                    case 4:
                        System.out.println("Enter ID to delete: ");
                        int idToDelete = scanner.nextInt();
                        if (service.deleteById(idToDelete)) {
                            System.out.println("Deleted expense #" + idToDelete);
                        } else {
                            System.out.println("No expense found with ID " + idToDelete);
                        }
                        break;

                    case 5:
                        System.out.println("Total spent: " + service.getTotalSpent());
                        break;

                    case 6:
                        System.out.println("Goodbye!");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid option. Try 1-6.");
            }
        }
    }    
}
