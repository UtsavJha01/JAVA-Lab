import java.util.Scanner;

public class relational {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The First Number: ");
        int a = sc.nextInt();
        System.out.println("Enter The Second Number: ");
        int b = sc.nextInt();
        System.out.println("a is equal to b: " + (a==b));
        System.out.println("a is not equal to b: " + (a!=b));
        System.out.println("a is greater than  b: " + (a>b));
        System.out.println("a is less than to b: " + (a<b));


    }
}
