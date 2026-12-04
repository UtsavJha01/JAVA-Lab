import java.util.Scanner;

public class Arithmetic {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The First Number: ");
        int a = sc.nextInt();
        System.out.println("Enter The Second Number: ");
        int b = sc.nextInt();

        int sum = a + b;
        int prod = a*b;
        int rem = a%b;
        int diff = a - b;


        System.out.println("The Sum of both number is: " + sum);
        System.out.println("The Product of both number is: " + prod);
        System.out.println("The Remainder of both number is: " + rem);
        System.out.println("The Difference Between Two Number is: " + diff);
    }
}
