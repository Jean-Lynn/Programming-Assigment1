package za.ac.sbapp;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.ArrayList;

public class TestSB {
    @Test
    public void testInheritanceAndReport() {
        List<Animal> shelter = new ArrayList<>();
        shelter.add(new Dog("D",1,"X"));
        shelter.add(new Cat("C",2,"Y"));
        assertEquals("Woof", shelter.get(0).speak());
        assertEquals("Meow", shelter.get(1).speak());
    }
}

