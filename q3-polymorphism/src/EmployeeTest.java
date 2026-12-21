// Name: BENJAMIN BENNIN
// Student ID: 22484744
// Question: 3 - Polymorphism

public class EmployeeTest {

    public static void main(String[] args) {

        Employee employee1 = new Employee(
                "Abigail Bennin", "EMQ001", 3900
        );

        HourlyEmployee employee2 = new HourlyEmployee(
                "Michael Amoh", "EMP102", 25, 200
        );

        CommissionEmployee employee3 = new CommissionEmployee(
                "Bismark Doughan", "EMP303", 2800, 10900, 0.05
        );

        Intern employee4 = new Intern(
                "Marry Quansah", "EMP604"
        );

        Employee[] employees = {
                employee1, employee2, employee3, employee4
        };

        System.out.println("EMPLOYEE PAYROLL SYSTEM");
        System.out.println("========================");

        for (Employee employee : employees) {
            System.out.println(employee);
            System.out.println(Payroll.describe(employee));
            System.out.println("--------------------------------");
        }

        System.out.printf("Total Payroll: GHS %.2f%n",
                Payroll.totalPayroll(employees));

        System.out.println("\nBONUS CALCULATIONS");
        System.out.printf("Default 10%% Bonus for Abigail: GHS %.2f%n",
                Payroll.calculateBonus(employee1));

        System.out.printf("Custom 15%% Bonus for Abigail: GHS %.2f%n",
                Payroll.calculateBonus(employee1, 15));
    }
}