import java.util.ArrayList;

abstract class Employee {
    private String name;
    private int id;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;

    }

    public String getName() {
        return name;

    }

    public int getId() {
        return id;
    }

    public abstract double calculateSalary();

    @Override
    public String toString() {
        return "Employee[name=" + name + ",id=" + id + ",salary=" + calculateSalary() + "]";
    }
}
class FullTimeEmployee extends Employee{
    private double monthlySalary;

    public FullTimeEmployee(String name,int id,double monthlySalary)
    {
        super(name,id);
        this.monthlySalary=monthlySalary;
    }

    @Override
    public double calculateSalary()
    {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(String name, int id, int hoursWorked, double hourlyRate) {
        super(name, id);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {

        return hoursWorked * hourlyRate;
    }
}

    class PayrollSystem{
        private ArrayList<Employee> employeeList;

        public PayrollSystem(){
            employeeList=new ArrayList<>();

    }
    public void addEmployee(Employee employee)
    {
        employeeList.add(employee);
    }
        public void removeEmployee(int id) {
            Employee employeeToRemove = null;
            for (Employee employee : employeeList) {
                if (employee.getId() == id) {
                    employeeToRemove = employee;
                    break;
                }
            }
            if (employeeToRemove != null) {
                employeeList.remove(employeeToRemove);
            }
        }

        public void displayEmployees() {
            for (Employee employee : employeeList) {
                System.out.println(employee);
            }
        }
    }
// ss <shortcut actionId="Run"/> or
// click the <icon src="AllI
// cons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        PayrollSystem payrollSystem = new PayrollSystem();

        FullTimeEmployee emp1 = new FullTimeEmployee("John Doe", 101, 5000.0);
        FullTimeEmployee emp2 = new FullTimeEmployee("Alex", 102, 8000.0);
        PartTimeEmployee emp3 = new PartTimeEmployee("Jane Smith", 103, 30, 15.0);
        PartTimeEmployee emp4 = new PartTimeEmployee("David", 104, 20, 15.0);

        payrollSystem.addEmployee(emp1);
        payrollSystem.addEmployee(emp2);
        payrollSystem.addEmployee(emp3);
        payrollSystem.addEmployee(emp4);


        System.out.println("Initial Employee Details:");
        payrollSystem.displayEmployees();

        System.out.println("\nRemoving Employee...");
        payrollSystem.removeEmployee(101);

        System.out.println("\nRemaining Employee Details:");
        payrollSystem.displayEmployees();

        }
    }
