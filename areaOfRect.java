import java.util.Scanner;

public class areaOfRect {
    static double area(double length , double width){
        return length * width;
    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enetr The length of Rectangle: ");
        double length = sc.nextDouble();

        System.out.println("Enetr The width of Rectangle: ");
        double width = sc.nextDouble();

        double result = area(length,width);
        System.out.println("The area of Rectangle is: " + result);
    }
}