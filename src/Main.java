static Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
static ExpenseManager manager = new ExpenseManager();
static ExpenseStorage storage = new ExpenseStorage();

void main() {


    int option = 0;
    boolean running = true;

    System.out.println("Welcome to the Money History system!");


    manager.loadExpenses(storage.load());
    while (running) {
        System.out.println("1. Add expense\n" +
                "2. List all expenses\n" +
                "3. Show total spent\n" +
                "4. Show total by category\n" +
                "5. Remove expense\n" +
                "6. Exit\n");
        System.out.print("Enter your choice: ");

        try {
            option = scanner.nextInt();
        }catch(InputMismatchException e){
            System.out.println("Please enter a valid choice");
            scanner.nextLine();
            continue;
        }
        System.out.println();


        switch (option) {
            case 1 -> addExpense();
            case 2 -> listAllExpenses();
            case 3 -> totalSpent();
            case 4 -> totalByCategory();
            case 5  -> removeExpense();
            case 6 -> running = false;
            default -> System.out.println("Invalid option");
        }
    }
}

static void addExpense(){


    scanner.nextLine();
    boolean addingCategory = true;

    BigDecimal amount;

    while (addingCategory) {
        System.out.print("Enter category (0 to exit): ");
        String category = scanner.nextLine().trim().toLowerCase();

        if(category.isBlank()){
            System.out.println("Invalid category");
        }else if (category.equals("0")) {
            addingCategory = false;
        } else {
            boolean addingAmounts = true;
            while (addingAmounts) {
                System.out.print("Enter amount for " + category + " (0 to exit): ");
                try {
                    amount = scanner.nextBigDecimal();
                } catch (InputMismatchException e){
                    System.out.println("Please enter a valid amount");
                    scanner.nextLine();
                    continue;
                }

                if (amount.compareTo(BigDecimal.ZERO) == 0) {
                    addingAmounts = false;
                    scanner.nextLine();
                } else if (amount.compareTo(BigDecimal.ZERO) < 0) {
                    System.out.println("Invalid amount");
                } else {
                    scanner.nextLine();
                    System.out.print("Enter a description: ");
                    String description = scanner.nextLine().trim();
                    manager.addExpense(category, amount, description);
                    storage.save(manager.getExpenses());
                }
            }
            System.out.println();
        }
    }
}

static void listAllExpenses() {

    List<Expense> expenses = manager.getExpenses();
    if (expenses.isEmpty()) {
        System.out.println("No expenses found\n");
        return;
    }

    List<String> uniqueCategories = new ArrayList<>();
    for (Expense expense : expenses) {
        if (!uniqueCategories.contains(expense.getCategory())) {
            uniqueCategories.add(expense.getCategory());
        }
    }

    System.out.println("Expenses:");
    for (String unicCat : uniqueCategories) {
        System.out.println(unicCat + ":");
        int count = 1;

        for (Expense expense : expenses) {
            if (expense.getCategory().equals(unicCat)) {

                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
                System.out.printf("%d. [%s] $%.2f - %s\n", count, expense.getDate().format(formatter), expense.getAmount(), expense.getDescription());
                count++;
            }
        }
        System.out.println();
    }
}

static void totalSpent(){

    if(manager.getExpenses().isEmpty()){
        System.out.println("No expenses found\n");
        return;
    }

    BigDecimal total = manager.getTotalSpent();
    System.out.printf("Total spent: $%.2f\n", total);
    System.out.println();
}

static  void totalByCategory(){

    if(manager.getExpenses().isEmpty()){
        System.out.println("No expenses found\n");
        return;
    }

    scanner.nextLine();
    boolean running = true;


    while (running) {
        System.out.print("Enter category (0 to exit): ");
        String targetCategory = scanner.nextLine().trim();


        if(targetCategory.isBlank()){
            System.out.println("Invalid category");
        } else if (targetCategory.equals("0")) {
            running = false;
        } else {
        BigDecimal total = manager.getTotalByCategory(targetCategory);


            if (total.compareTo(BigDecimal.ZERO) > 0) {
                System.out.printf("Total spent in %s: $%.2f\n", targetCategory, total);
            } else {
                System.out.println("Invalid category");
            }
            System.out.println();
        }
    }
}

static void removeExpense(){
    List<Expense> expenses = manager.getExpenses();
    if (expenses.isEmpty()) {
        System.out.println("No expenses found\n");
    }

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    System.out.println("Expenses:");
    for(int i = 0; i < expenses.size(); i++){
        Expense expense = expenses.get(i);
        System.out.printf("%d. [%s] %s - %.2f (%s)\n",
                i + 1, expense.getDate().format(formatter), expense.getCategory(), expense.getAmount(), expense.getDescription());
    }
    System.out.println();

    System.out.print("Enter the number of the expense to remove (0 to cancel): ");
    int choice;
    try {
        choice = scanner.nextInt();
    } catch (InputMismatchException e){
        System.out.println("Please enter a valid choice");
        scanner.nextLine();
        return;
    }

    if (choice == 0){
        System.out.println("Exited\n");
        return;
    }

    if(manager.removeExpense(choice - 1)){
        storage.save(manager.getExpenses());
        System.out.println("Expenses removed");
    } else {
        System.out.println("Invalid expense number");
    }
}


