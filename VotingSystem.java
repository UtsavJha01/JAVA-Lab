import java.util.Scanner;

public class VotingSystem {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your age: ");
        int age = sc.nextInt();
        try{
            if(age < 18){
                throw new ArithmeticException("Ineligible to cast the vote...");
            }
            else{
                System.out.println("Eligible to cast the vote...");
            }
        }
        catch(ArithmeticException e){
            System.out.println("Exception: "+e.getMessage());
        }
    }
}
