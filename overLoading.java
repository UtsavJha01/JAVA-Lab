import java.util.Scanner;

public class overLoading {
    void show(){
        System.out.println("Hello World!");
    }
    void show(int a){
        System.out.println("Number is: "+a);
    }

    static void main(String[] args) {
        overLoading ol = new overLoading();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        ol.show();
        ol.show(num);
    }
}
