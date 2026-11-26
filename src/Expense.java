import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Expense {

    private String category;
    private BigDecimal amount;
    private String description;
    private LocalDateTime date;

    public Expense(String category, BigDecimal amount, String description) {
        this.category = category;
        this.amount = amount;
        this.description = description;
        this.date = LocalDateTime.now();
    }

    public Expense(String category, BigDecimal amount, String description, LocalDateTime date) {
        this.category = category;
        this.amount = amount;
        this.description = description;
        this.date = date;
    }

    public String getCategory() {
        return category;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public String toCSV(){
        return date + "," + category + "," + amount + "," + description;
    }
}
