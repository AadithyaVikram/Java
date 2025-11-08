package stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CheckLIst {
    public static void main(String[] args) {
        List<Order> orders=new ArrayList<>();
        Order order=new Order("A");
        List<Product> products= Arrays.asList(new Product("1","cell",true),
            new Product("2","tv",false));
        order.setList(products);
        orders.add(order);


        Order order1=new Order("B");
        order1.setList(Arrays.asList(new Product("3","chips",true),new Product("4", "watch", true)));
        orders.add(order1);
        Order order2=new Order("C");
        order2.setList(Arrays.asList(new Product("5", "computer", false)));
        orders.add(order2);

        System.out.println(orders.stream().filter(ord-> ord.getList().stream().anyMatch(prod-> !prod.getAvailable())).map(Order::getCustomerName).toList());
    }
}
