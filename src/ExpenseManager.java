import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ExpenseManager {
    private List<Expense> expenses = new ArrayList<>();

    public void addExpense(String category, BigDecimal amount, String description) {
        Expense newExpense = new Expense(category, amount, description);
        expenses.add(newExpense);
    }

    public List<Expense> getExpenses() {
        return expenses;
    }

    public BigDecimal getTotalSpent() {
        BigDecimal total = BigDecimal.ZERO;

        for (Expense expense : expenses) {
            total = total.add(expense.getAmount());
        }

        return total;
    }

    public BigDecimal getTotalByCategory(String category) {
        BigDecimal total = BigDecimal.ZERO;

        for (Expense expense : expenses) {
            if (expense.getCategory().equalsIgnoreCase(category)) {
                total = total.add(expense.getAmount());
            }
        }
        return total;
    }

    public void loadExpenses(List<Expense> loadExpenses) {
        this.expenses.addAll(loadExpenses);
    }

    public boolean removeExpense(int index) {
        if (index < 0 || index >= expenses.size()) {
            return false;
        } else {
            expenses.remove(index);
            return true;
        }
    }
}
