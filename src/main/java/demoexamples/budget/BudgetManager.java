package demoexamples.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BudgetManager {
    public enum Category {food,rent,entertainment,transportation}
    private List<Transaction> transactionList=new ArrayList<>();

    public void addTransaction(Transaction transaction){
        transactionList.add(transaction);
    }
    public void deleteTransaction(Transaction transaction){
        transactionList.remove(transaction);
    }
    public List<Transaction> allTransaction(){
        return transactionList;
    }
    public void costByCategory(){
        for (Category s:Category.values()){
            System.out.println(s+": "+transactionList.stream().filter(t->t.getCategory().equals(s)).map(Transaction::getAmount).reduce((x,y)->x+y).orElse(0));
        }
    }
    public  void totalCost(){
        System.out.println(transactionList.stream().collect(Collectors.summingInt(Transaction::getAmount)));
    }

}
