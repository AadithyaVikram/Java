package demoexamples;


import demoexamples.animal.*;
import demoexamples.budget.BudgetManager;
import demoexamples.budget.Transaction;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        BudgetManager budgetManager=new BudgetManager();
        Transaction transaction=new Transaction(290, LocalDate.of(2024, 5, 15), "biryani", BudgetManager.Category.food);
        budgetManager.addTransaction(new Transaction(100, LocalDate.now(),"to my frnd", BudgetManager.Category.transportation));
        budgetManager.addTransaction(transaction);
        System.out.println(budgetManager.allTransaction());
        budgetManager.deleteTransaction(transaction);
        budgetManager.costByCategory();
        budgetManager.totalCost();
        Animal animal=new Bird("peacock", "bird", 45);
        System.out.println(animal.describe());
        ((Bird) animal).fly();
        Animal animal1=new Fish("stingray", "fish", 23);
        System.out.println(animal1.describe());
        ((Fish) animal1).swim();
        Animal duck=new Duck("duck", "duck",21 );
        System.out.println(duck.describe());
        Animal animal2=new Mammal("mammal","mammal",42);
        System.out.println(animal2.describe());
        
    }
}