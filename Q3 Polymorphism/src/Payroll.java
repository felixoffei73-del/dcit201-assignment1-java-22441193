//Student Name: Felix Offei
//Student ID: 22441193
//Question Num3: Polymorphism

public class Payroll {

    public static double totalPayroll(Employee[] staff) {

        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    // Default bonus of 10%
    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    // Bonus using a given percentage
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    // Describe employee information
    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {
            return e.getName() + " worked "
                    + hourly.getHoursWorked() + " hours.";
        }

        else if (e instanceof CommissionEmployee commission) {
            return e.getName() + " made sales of GHS "
                    + String.format("%.2f", commission.getSalesTotal());
        }

        else {
            return e.getName() + " is on a fixed amount.";
        }
    }
}

