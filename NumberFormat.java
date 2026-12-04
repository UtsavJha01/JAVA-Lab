public class NumberFormat {
    static void main(String[] args) {
        String s ="Utsav";
        try{
            int n = Integer.parseInt(s);
            System.out.println(n);

        } catch (NumberFormatException e) {
            System.out.println("Invalid Number Format");
        }
    }
}
