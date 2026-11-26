import java.io.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ExpenseStorage {
    private static final String FILENAME = "expenses.csv";

    public void save (List<Expense> expenses){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILENAME))) {
            for (Expense expense : expenses){
                writer.write(expense.toCSV());
                writer.newLine();
            }
        } catch (IOException e){
            System.out.println("Error saving expenses: " + e.getMessage());
        }
    }

    public List<Expense> load(){
        List<Expense> expenses = new ArrayList<>();
        File file = new File(FILENAME);

        if (!file.exists()){
            return expenses;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))){
            String line;
            while ((line = reader.readLine()) != null){
                if(line.isBlank()) continue;

                String[] parts = line.split(",", 4);
                LocalDateTime date = LocalDateTime.parse(parts[0]);
                String category = parts[1];
                BigDecimal amount = new BigDecimal(parts[2]);
                String description = parts[3];

                expenses.add(new Expense(category, amount, description, date));
            }
        } catch (IOException e){
            System.out.println("Error loading expenses: " + e.getMessage());
        }
        return expenses;
    }
}
