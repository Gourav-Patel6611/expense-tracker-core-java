import java.util.*;
public class ExpenseService {
    private Map<Integer, Expense> expenses = new HashMap<>();
    
    public void addExpense(Expense expense) {
        expenses.put(expense.getId(), expense);
    }
    public Expense getById(int id) {
        return expenses.get(id); //0(1) lookup!
    }
    public boolean deleteById(int id) {
        return expenses.remove(id) != null; //0(1) delete!
    }
    public List<Expense> getAllExpenses() {
        return new ArrayList<>(expenses.values());
    }

    public List<Expense> getExpensesByCategory(String category) {
        List<Expense> result = new ArrayList<>();
        for (Expense e: expenses.values()) {
            if (e.getCategory().equalsIgnoreCase(category)) {
                result.add(e);
            }
        }
        return result;
    }

    public double getTotalSpent() {
        double total = 0;
        for (Expense e : expenses.values()) {
            total += e.getAmount();
        }
        return total;
    }
}