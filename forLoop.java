import java.util.Scanner;

public class forLoop {
    public static void main() {
        Scanner sc = new Scanner(System.in);

        int n;
        System.out.println("Enter a Number: ");
        n = sc.nextInt();

        for(int i = 1; i<= n; i++){
            System.out.println(i);
        }
    }
}
