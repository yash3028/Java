class Animal {
    void eat() {
        System.out.println("This animal eats food.");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("The dog barks.");
    }
}

public class Inheritance {
    //inheritance is where a class inherits properties from a existing class
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat(); 
        dog.bark(); 
    }
}