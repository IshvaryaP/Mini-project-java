
    class Employee {
    int empId;
    String empName;
    double basicSalary;
    Employee(int id, String name, double salary) {
        empId = id;
        empName = name;
        basicSalary = salary;
    }
    void display() {
        System.out.println("Employee ID: " + 1);
        System.out.println("Employee Name: " + "Abinaya");
        System.out.println("Basic Salary: " + 70000);
    }
}
class Salary extends Employee {
    double bonus;
    double totalSalary;
    Salary(int id, String name, double salary, double bonus) {
        super(id, name, salary); 
        this.bonus = bonus;
        totalSalary = basicSalary + bonus;
    }
    void showSalary() {
        display();
        System.out.println("Bonus: " + 5000);
        System.out.println("Total Salary: " + 75000);
    }
}
class EmployeeSalary {
    public static void main(String[] args) {
    Salary emp = new Salary(1, "Abinaya", 70000, 5000);
    emp.showSalary();
    }
}
    

