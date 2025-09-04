
package za.ac.sbapp;

public class Dog extends Animal {
    private String breed;
    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }
    @Override
    public String speak() { return "Woof"; }
    @Override
    public String info() { return super.info() + " breed " + breed; }
}
    

