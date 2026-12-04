class Person{
    String name = "Utsav";
    void displayIdentity(){
        System.out.println("Name: "+name);
    }
}
class Employee1 extends Person{
    int employeeid = 1024;
    void displayJob(){
        System.out.println("Employee ID: " +employeeid);
    }
}
class Manager extends Employee1{
    String department = "Engineering";
    void displayDetails(){
        displayIdentity();
        displayJob();
        System.out.println("Department: "+ department);
    }
}
public class MainCorporate {
    static void main(String[] args) {
        Manager mgr = new Manager();
        mgr.displayDetails();
    }
}
