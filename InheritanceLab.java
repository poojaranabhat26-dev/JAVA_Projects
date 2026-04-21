// Base Class
class Animal {
    void eat() { System.out.println("This animal eats food."); }
}

// 1. Simple Inheritance (Animal -> Dog)
class Dog extends Animal {
    void bark() { System.out.println("The dog barks."); }
}

// 2. Multilevel Inheritance (Animal -> Dog -> Puppy)
class Puppy extends Dog {
    void weep() { System.out.println("The puppy weeps."); }
}

// 3. Hierarchical Inheritance (Animal -> Cat)
class Cat extends Animal {
    void meow() { System.out.println("The cat meows."); }
}

public class InheritanceLab {
    public static void main(String[] args) {
        System.out.println("--- Multilevel Demo ---");
        Puppy myPuppy = new Puppy();
        myPuppy.eat();  // Inherited from Animal
        myPuppy.bark(); // Inherited from Dog
        myPuppy.weep(); // Own method

        System.out.println("\n--- Hierarchical Demo ---");
        Cat myCat = new Cat();
        myCat.eat();    // Inherited from Animal
        myCat.meow();   // Own method
    }
}