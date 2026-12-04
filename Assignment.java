import java.util.Scanner;

public class Assignment {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The First Number: ");
        int a = sc.nextInt();
        System.out.println("Enter The Second Number: ");
        int b = sc.nextInt();
        System.out.println("The value of a Before Swap: " + a);
        System.out.println("The value of b Before Swap: " + b);
        int temp;
        temp = a;
        a = b;
        b = temp;
        System.out.println("The value of a After Swap: " + a);
        System.out.println("The value of b After Swap: " + b);

    }
}
