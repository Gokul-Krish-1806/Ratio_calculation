package Upcast;

class Animal {
    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog bark");
    }
}

public class Demo {
    public static void main(String[] args) {

        Animal a = new Dog(); // Step 1 (Upcasting)
        
          

        a.sound();           

        
    }
}








