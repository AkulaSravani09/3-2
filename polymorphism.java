class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    // Java automatically overrides because the name is the same
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    void sound() {
        System.out.println("Cat meows");
    }
}

public class polymorphism {
    public static void main(String[] args) {
        Animal a; 

        a = new Dog(); 
        a.sound();     // Runs Dog's sound()
        
        a = new Cat(); 
        a.sound();     // Runs Cat's sound()
    }
}