import java.util.Scanner;

public class whileLoop {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n;

        System.out.println("Enter a Number: ");
        n= sc.nextInt();

        while(n>0){
            System.out.println(n);
            n--;
        }
    }
}
