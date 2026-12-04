import java.util.Scanner;

public class areaOfSquare {
    static double area(double a){
        return a*a;
    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enetr The side of the Square: ");
        double a = sc.nextDouble();

        double result = area(a);
        System.out.println("The area of Square is: " + result);
    }
}