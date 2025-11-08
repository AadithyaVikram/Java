package demoexamples.shoppingcart;

public class Service {

    Cart getCart(){
        return new Cart();
    }

    void addItemToCart(Cart cart,Item item){
        cart.add(item);
    }

    int getTotalPrice(Cart cart){
        return cart.totalPrice();
    }

    void removeItemFromCart(Cart cart,Item item){
        cart.remove(item);
    }
}
