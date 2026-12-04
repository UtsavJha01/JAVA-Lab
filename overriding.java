class Animal2{
    public void makeSound(){
        System.out.println("The animal makes a generic sound.");
    }
}

class Dog2 extends Animal2{
    @Override
    public void makeSound(){
        System.out.println("The dog barks: Woof! Woof!");
    }
}

public class overriding {
    static void main(String[] args) {
        Animal2 genericAnimal = new Animal2();
        genericAnimal.makeSound();

        Dog2 myDog = new Dog2();
        myDog.makeSound();

        Animal2 polymorphicDog = new Dog2();
        polymorphicDog.makeSound();
    }
}
