package demoexamples.animal;

public class Duck extends Animal implements Flyable,Swimmable{
    public Duck(String name, String species, Integer age) {
        super(name, species, age);
    }

    @Override
    public String describe() {
        return "this is duck";
    }

    @Override
    public void fly() {
        System.out.println("duck can fly");
    }

    @Override
    public void swim() {
        System.out.println("duck can swim");
    }
}
