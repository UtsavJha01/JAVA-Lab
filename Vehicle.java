//Multilevel Inheritence

class Vehicle {
    Vehicle() {

        System.out.println ("This is a vehicle");
    }
}
class Car extends Vehicle{
    Car(){

        System.out.println("This Vehicle is A car");
    }
}
class Utsav extends Car{
    Utsav(){
        System.out.println("this car is owned by Utsav");
    }
}
class Test{
    static void main(String[] args) {

        Utsav abc = new Utsav();
    }
}