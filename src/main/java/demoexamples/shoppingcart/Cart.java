package demoexamples.shoppingcart;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Cart {
    List<Item> list = new ArrayList<>();

    void add(Item item){
        list.add(item);
    }
    void remove(Item item){
        list.remove(item);
    }
    int totalPrice(){
        int price=0;
        Iterator iterator= list.iterator();
        while (iterator.hasNext()){
            Item item= (Item) iterator.next();
            price+=item.getPrice();
        }
        return price;
    }
}
