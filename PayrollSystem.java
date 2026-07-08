import java.util.Scanner;

public class PayrollSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double salary = sc.nextDouble();

        double bonus = salary * 0.10;
        double totalSalary = salary + bonus;

        System.out.println("\n----- Payroll Details -----");
        System.out.println("Employee Name : " + name);
        System.out.println("Basic Salary  : ₹" + salary);
        System.out.println("Bonus (10%)   : ₹" + bonus);
        System.out.println("Total Salary  : ₹" + totalSalary);

        sc.close();
    }
}