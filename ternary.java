import java.util.Scanner;

public class ternary {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The First Number: ");
        int a = sc.nextInt();
        System.out.println("Enter The Second Number: ");
        int b = sc.nextInt();
        int greatest = a>b?a:b;
        System.out.println("The Greatest number is: " +greatest);
    }
}
