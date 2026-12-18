import java.util.Scanner;

class Candidate extends Thread{
    String name;
    Candidate(String name){
        this.name = name;
    }
    public void run(){
        System.out.println(name + " Is writing the exam...");
    }
}

public class examSimulation {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the name of first candidate: ");
        String name1 = sc.nextLine();

        System.out.print("Enter the name of second candidate: ");
        String name2 = sc.nextLine();

        Candidate c1 = new Candidate(name1);
        Candidate c2 = new Candidate(name2);

        c1.start();
        c2.start();
    }
}
