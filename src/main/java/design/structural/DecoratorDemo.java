package design.structural;

interface Coffee{
    int cost();
    void order();
}

class PlainCoffee implements  Coffee{


    @Override
    public int cost() {
        return 100;
    }

    @Override
    public void order() {
        System.out.println("Coffee");
    }
}

abstract class CoffeeDecorator implements Coffee{
    private Coffee coffeeDecorator;
    CoffeeDecorator(Coffee coffeeDecorator){
        this.coffeeDecorator=coffeeDecorator;
    }

    @Override
    public void order() {
        coffeeDecorator.order();
    }

    @Override
    public int cost() {
        return coffeeDecorator.cost();
    }
}

class WithSugar extends CoffeeDecorator{
    @Override
    public void order() {
        super.order();
        System.out.println("with sugar");
    }

    WithSugar(Coffee coffeeDecorator) {
        super(coffeeDecorator);
    }

    @Override
    public int cost() {
        return super.cost()+100;
    }
}

class WithBiscuit extends CoffeeDecorator{
    WithBiscuit(Coffee coffeeDecorator) {
        super(coffeeDecorator);
    }

    @Override
    public void order() {
        super.order();
        System.out.println("with biscuit");
    }

    @Override
    public int cost() {
        return super.cost()+100;
    }
}

public class DecoratorDemo {
    public static void main(String[] args) {
        Coffee coffee=new PlainCoffee();
        coffee.order();
        System.out.println(coffee.cost());
        coffee=new WithSugar(coffee);
        coffee.order();
        System.out.println(coffee.cost());
        coffee=new WithBiscuit(coffee);
        coffee.order();
        System.out.println(coffee.cost());
    }
}
