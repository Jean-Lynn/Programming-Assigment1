
package za.ac.sbapp;
import java.util.ArrayList;
import java.util.List;

public class SBMain {
    public static void main(String[] args) {
        List<Animal> shelter = new ArrayList<>();
        shelter.add(new Dog("Rex", 3, "Labrador"));
        shelter.add(new Cat("Mittens", 2, "Tabby"));

        System.out.println("=== Animal Shelter Report ===");
        int count = 0;
        for (Animal a : shelter) {
            System.out.println(a.info() + " speaks: " + a.speak());
            count++;
        }
        System.out.println("Total animals: " + count);
    }
}
    

