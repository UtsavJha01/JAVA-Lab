public class StringIndexBound {
    static void main(String[] args) {
        String s = "Utsav";
        try{
            System.out.println(s.charAt(10));
        }
        catch(StringIndexOutOfBoundsException e){
            System.out.println("Invalid String index");
        }
    }
}
