public class TypeChange {
    void show(int a, int b){
        System.out.println("Sum is: "+ (a+b));
    }
    void show(double a, double b){
        System.out.println("Sum is: "+ (a+b));
    }

    static void main(String[] args) {
        TypeChange obj = new TypeChange();
        obj.show(18, 30);
        obj.show(30.47,21.28);
    }
}
