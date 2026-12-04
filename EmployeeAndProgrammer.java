class Employee{
    double salary = 50000.0;

    void work (){
        System.out.println("Employee is working...");
    }
}

class Programmer extends Employee{
    double bonus = 12000.0;

    void debugCode(){
        System.out.println("Programmer is writing and debugging the code...");
    }
}

public class EmployeeAndProgrammer {
    static void main(String[] args) {
        Programmer prog = new Programmer();

        prog.work();
        System.out.println("Base Salary: $" + prog.salary);
        prog.debugCode();
        System.out.println("Bonus: $" + prog.bonus);

        System.out.println("Total Compensation: $ " + (prog.salary+prog.bonus));
    }
}
