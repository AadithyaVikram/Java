package demoexamples.animal;

public class Mammal extends Animal{
    public Mammal(String name, String species, Integer age) {
        super(name, species, age);
    }

    @Override
    public String describe() {
        return "this is a mammal";
    }
}
