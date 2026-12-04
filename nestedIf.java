import java.util.Scanner;

public class nestedIf {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age: ");
        int age = sc.nextInt();

        if(age >= 18){
            if(age >= 20){
                System.out.println("The User is an adult and eligible to vote!!");

            }
            else {
                System.out.println("The user is a teenager and eligible to vote!! ");
            }
        }
        else{
            System.out.println("The user is a child!");
        }
    }
}
