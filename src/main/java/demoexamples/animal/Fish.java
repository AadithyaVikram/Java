package demoexamples.animal;

public class Fish extends Animal implements Swimmable{
    public Fish(String name, String species, Integer age) {
        super(name, species, age);
    }

    @Override
    public String describe() {
        return "this is a fish";
    }

    @Override
    public void swim() {
        System.out.println("fish can swim");
    }
}
