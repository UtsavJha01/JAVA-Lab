import java.util.Scanner;

public class ladderIf {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your age: ");
        int age = sc.nextInt();

        if(age < 13){
            System.out.println("Child");
        }
        if(age < 20){
            System.out.println("Teenager");
        }
        if(age < 40){
            System.out.println("Adult");
        }
        else{
            System.out.println("Old");
        }

    }
}
