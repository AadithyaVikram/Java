package demoexamples.budget;

import java.time.LocalDate;


public class Transaction {


    private Integer amount;
    private LocalDate date;
    private String description;
    private BudgetManager.Category category;

    public Transaction(Integer amount, LocalDate date, String description, BudgetManager.Category category) {
        this.amount = amount;
        this.date = date;
        this.description = description;
        this.category = category;
    }

    public Integer getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public BudgetManager.Category getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "amount=" + amount +
                ", date=" + date +
                ", description='" + description + '\'' +
                ", category=" + category +
                '}';
    }
}
