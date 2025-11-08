package demoexamples.animal;

public abstract class Animal {
    String name;
    String species;
    Integer age;
    abstract public String describe();

    public Animal(String name, String species, Integer age) {
        this.name = name;
        this.species = species;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public Integer getAge() {
        return age;
    }
}
