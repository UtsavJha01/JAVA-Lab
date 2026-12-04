class Animal1{
    void eat(){
        System.out.println("Eating Food...");
    }
}
class Dog1 extends Animal1{
    void bark(){
        System.out.println("Barking...");
    }
}
class puppy extends Dog1{
    void weep(){
        System.out.println("Weeping...");
    }
}

public class MainAnimal{
    static void main(String[] args) {
        puppy myPuppy = new puppy();
        myPuppy.eat();
        myPuppy.bark();
        myPuppy.weep();
    }
}