
import java.util.Scanner;

class Demo1 {

    public static void main(String[] args) {
        System.out.println(" First Program  in   Java.Welcome  to the session");
        Employee employee = new Employee();
        //employee.getEmployeeDetails();
        employee.displayEmployeeDetails();

        Employee employee1 = new Employee("Raj", 45, 89000.0);
        employee1.displayEmployeeDetails();
    }
}

class Employee {

    String name;
    int age;
    double salary;

    //parameterless constructor
    public Employee() {
        name = "Unknown";
        age = 21;
        salary = 25000;
        System.out.println("I am constructor");
    }

//parametrised constructor
    public Employee(String name1, int age1, double sal) {
        this.name = name1;
        this.age = age1;
        this.salary = sal;

    }

    // Method to get employee details from user
    void getEmployeeDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee Name: ");
        name = sc.nextLine();
        System.out.print("Enter Employee Age: ");
        age = sc.nextInt();
        System.out.print("Enter Employee Salary: ");
        salary = sc.nextDouble();
    }

    // Method to display employee details
    void displayEmployeeDetails() {
        System.out.println("\n--- Employee Details ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: ₹" + salary);
    }
}
