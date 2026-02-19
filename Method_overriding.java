class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

public class Method_overriding {
    //allows a subclass to provide specific implementation for a method that is already defined in its superclass
    public static void main(String[] args) {
        Animal animal = new Cat();
        animal.sound(); 
    }
}