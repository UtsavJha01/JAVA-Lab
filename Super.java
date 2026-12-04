class Parent{
    public void display(){
        System.out.println("Executing baseline parent configuration.");
    }
}
class Child extends Parent{
    @Override
    public void display(){
        super.display();
        System.out.println("Executing custom child features.");
    }
}

public class Super {
    static void main(String[] args) {
        Child obj = new Child();
        obj.display();
    }
}
