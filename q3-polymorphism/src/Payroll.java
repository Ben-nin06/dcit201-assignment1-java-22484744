// Name: BENJAMIN BENNIN
// Student ID: 22484744
// Question: 3 - Polymorphism

public class Payroll {

    public static double totalPayroll(Employee[] employees) {

        double total = 0;

        for (Employee employee : employees) {
            total += employee.calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee employee) {

        return employee.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee employee, double percent) {

        return employee.calculatePay() * (percent / 100);
    }

    public static String describe(Employee employee) {

        if (employee instanceof HourlyEmployee hourly) {

            return "Hours Worked: " + hourly.getHoursWorked();

        } else if (employee instanceof CommissionEmployee commission) {

            return "Sales Total: GHS " +
                    String.format("%.2f", commission.getSalesTotal());

        } else if (employee instanceof Intern) {

            return "Fixed Monthly Stipend: GHS 1200.00";

        } else {

            return "Monthly Salary: GHS " +
                    String.format("%.2f", employee.calculatePay());
        }
    }
}