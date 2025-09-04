package org.example.abstarct;

import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        Dog d = new Dog(); // valid
        d.makeSound();
        //Animal a = new Animal(); // ❌ Not allowed — cannot instantiate abstract class
        Supplier<Dog> dogSupplier = Dog::new;
        Dog myDog = dogSupplier.get();
        myDog.makeSound();
    }
}
