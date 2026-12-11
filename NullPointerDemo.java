public class NullPointerDemo {
    static void main(String[] args) {
        String text = null;
        try{
            System.out.println("String length: "+text.length());
        }
        catch (NullPointerException e){
            System.out.println("Exception Caught: cannot call a meethod on a null object.");
        }
        System.out.println("Program Finished safely.");
    }
}
