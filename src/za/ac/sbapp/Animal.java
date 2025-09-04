
package za.ac.sbapp;


public class Animal {
    protected String name;
    protected int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String speak() { return ""; }
    public String info() { return name + " age " + age; }
}
    

