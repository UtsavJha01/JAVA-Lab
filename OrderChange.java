public class OrderChange {
    void show(int a, String b){
        System.out.println(a+" "+b);
    }
    void show(String a, int b){
        System.out.println(a+" "+b);
    }

    static void main(String[] args) {
        OrderChange obj = new OrderChange();
        obj.show(18, "Utsav");
        obj.show("Utsav",18);
    }
}
