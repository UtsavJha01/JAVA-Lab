abstract class Vehicle1 {
    abstract void startEngine();
}
class Car1 extends Vehicle1{
    @Override
    void startEngine(){
        System.out.println("Car Engine starts: Vroom Vroom!");
    }
}

class Bike extends Vehicle1{
    @Override
    void startEngine(){
        System.out.println("Bike engine starts: Kick Started");
    }
}
public class OverridingAbstract {
    static void main(String[] args) {
        Vehicle1 myCar =  new Car1();
        Vehicle1 myBike = new Bike();

        myCar.startEngine();
        myBike.startEngine();
    }
}
