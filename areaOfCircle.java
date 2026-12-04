import java.util.Scanner;

public class areaOfCircle {
    static double area(double radius){
        return Math.PI * radius * radius;
    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enetr The Radius of Circle: ");
        double radius = sc.nextDouble();

        double result = area(radius);
        System.out.println("The area of circle is: " + result);
    }
}