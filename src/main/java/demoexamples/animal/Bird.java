package demoexamples.animal;

public class Bird extends Animal implements Flyable{
    public Bird(String name, String species, Integer age) {
        super(name, species, age);
    }

    @Override
    public String describe() {
        return "this is a bird";
    }

    @Override
    public void fly() {
        System.out.println("will fly");
    }
}
