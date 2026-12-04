
import java.util.Scanner;

public class areaOfTriangle {
    static double area(double base, double height){
        return (base * height)/2;
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The base of triangle: ");
        double base = sc.nextDouble();

        System.out.println("Enter The height of Triangle: ");
        double height = sc.nextDouble();

        double result = area(base,height);
        System.out.println("The area of triangle is: "+result);
    }
}
