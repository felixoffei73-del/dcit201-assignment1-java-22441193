//Student Name: Felix Offei
//Student ID: 22441193
//Question Num3: Polymorphism
public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {

                new Employee("Ama Mensah", "ST001", 3000),

                new HourlyEmployee("Kofi Asare", "ST002", 20, 180),

                new CommissionEmployee("John Owusu", "ST003",
                        2000, 10000, 0.05),

                new Intern("Akosua Boateng", "ST004")
        };

        System.out.println("STAFF PAYROLL DETAILS");
        System.out.println("----------------------");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.println();

        System.out.printf("Total Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        System.out.println();

        System.out.printf("Default Bonus (10%%): GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));

        System.out.printf("Custom Bonus (15%%): GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));

        System.out.println();

        System.out.println("EMPLOYEE DESCRIPTIONS");
        System.out.println("----------------------");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
