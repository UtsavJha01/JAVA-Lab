import java.util.Scanner;

public class logical {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Year: ");
        int year = sc.nextInt();

        if(year % 4 == 0 && year % 100 != 0) {
            System.out.println("The Year is leap Year");
        }
        else{
            System.out.println("The Year is not a leap year");
        }
    }
}
