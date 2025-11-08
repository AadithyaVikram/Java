package design.creational;

interface Shape{
    void area();
}

class Circle implements Shape{
    @Override
    public void area(){
        System.out.println("circle");
    }
}

class Rectangle implements Shape{
    @Override
    public void area(){
        System.out.println("rectangle");
    }

}

class Factory{
    public Shape getShape(String string){
        if (string.toLowerCase().equals("circle"))return new Circle();
        else if (string.toLowerCase().equals("rectangle")) return new Rectangle();
        return null;
    }

}

public class FactoryDemo {
    public static void main(String[] args) {
        Factory factory=new Factory();
        Shape shape1=factory.getShape("circle");
        Shape shape2=factory.getShape("rectangle");
        shape2.area();
        shape1.area();
    }

}
