import java.util.Scanner;

public class doWhile {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int n;

            System.out.println("Enter a Number: ");
            n = sc.nextInt();

            do {
                System.out.println(n);
                n--;
            } while (n>0);
        }
}
