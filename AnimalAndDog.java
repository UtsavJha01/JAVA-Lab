class Animal{
    void eat() {
        System.out.println("This Animal is eating food...");
    }
}

class Dog extends Animal{
    void bark(){
        System.out.println("The Dog is barking...");
    }
}

public class AnimalAndDog {
    static void main(String[] args) {
        Dog myDog = new Dog();

        myDog.eat();
        myDog.bark();
    }
}
