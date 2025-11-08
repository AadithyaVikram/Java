package design.creational;

interface Prototype{
    Prototype clone();
}
class Car implements Prototype{
    private String name;

    public Car(String name) {
        this.name = name;
    }

    @Override
    public Prototype clone() {
        return new Car(name);
    }

    public void show(){
        System.out.println("Name:"+name);
    }
}

public class PrototypeDemo {
    public static void main(String[] args) {
        Car car=new Car("BMW");
        Car car1=(Car)car.clone();
        car1.show();
        car.show();
    }
}
