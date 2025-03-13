import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        PayrollSystem payrollSystem=new PayrollSystem();
        FullTimeEmployee emp1=new FullTimeEmployee("Vikas", 101, 28000);
        PartTimeEmployee emp2= new PartTimeEmployee("Vipul", 102, 310, 400);

        payrollSystem.addEmployee(emp1);
        payrollSystem.addEmployee(emp2);
        System.out.println("Initial Employee Details: ");
        payrollSystem.displayEmployee();
        payrollSystem.removeEmployee(101);
        System.out.println("Employee Details after removing: ");
        payrollSystem.displayEmployee();
    }
}